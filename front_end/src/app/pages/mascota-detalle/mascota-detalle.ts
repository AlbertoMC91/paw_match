import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { MascotaService, MascotaResponseDTO } from '../../core/mascota.service';
import { PerfilMascotaService, PerfilMascotaResponse } from '../../core/perfil-mascota.service';
import { MeGustaService } from '../../core/megusta.service';
import { MatchService } from '../../core/match.service';
import { AuthService } from '../../core/auth.service';

@Component({
  selector: 'app-mascota-detalle',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './mascota-detalle.html',
  styleUrl: './mascota-detalle.css',
})
export class MascotaDetalleComponent implements OnInit {
  id!: number;
  mascota?: MascotaResponseDTO;
  perfilMascota?: PerfilMascotaResponse | null;
  liked = false;
  matched = false;
  idMatch?: number | null;
  loading = true;
  error = false;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private mascotaService: MascotaService,
    private perfilMascotaService: PerfilMascotaService,
    private meGustaService: MeGustaService,
    private matchService: MatchService,
    public auth: AuthService
  ) {}

  ngOnInit(): void {
    this.id = Number(this.route.snapshot.paramMap.get('id'));
    this.cargarMascota();
  }

  private cargarMascota(): void {
    this.mascotaService.getById(this.id).subscribe({
      next: (m) => {
        this.mascota = m;
        this.loading = false;
        this.cargarPerfil();
        if (this.auth.isLoggedIn() && this.auth.getRole() === 'USER') {
          this.cargarEstadoUser();
        }
      },
      error: () => {
        this.error = true;
        this.loading = false;
      }
    });
  }

  private cargarPerfil(): void {
    this.perfilMascotaService.getByMascota(this.id).subscribe({
      next: (p) => { this.perfilMascota = p; },
      error: () => { this.perfilMascota = null; }
    });
  }

  private cargarEstadoUser(): void {
    this.meGustaService.check(this.id).subscribe({
      next: (r) => { this.liked = r.liked; },
      error: () => {}
    });
    this.matchService.check(this.id).subscribe({
      next: (r) => { this.matched = r.matched; this.idMatch = r.idMatch; },
      error: () => {}
    });
  }

  toggleLike(): void {
    if (!this.auth.isLoggedIn()) {
      this.router.navigate(['/login']);
      return;
    }
    if (this.liked) {
      this.meGustaService.quitar(this.id).subscribe({
        next: () => { this.liked = false; },
        error: () => {}
      });
    } else {
      this.meGustaService.dar(this.id).subscribe({
        next: () => { this.liked = true; },
        error: () => {}
      });
    }
  }

  solicitarAdopcion(): void {
    if (!this.auth.isLoggedIn()) {
      this.router.navigate(['/login']);
      return;
    }
    if (this.matched) return;
    this.matchService.crear(this.id).subscribe({
      next: (m) => {
        this.matched = true;
        this.idMatch = m.idMatch;
      },
      error: (err) => {
        if (err.status === 409) {
          this.matched = true;
        }
      }
    });
  }
}
