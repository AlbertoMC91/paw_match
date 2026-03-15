import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { AuthService } from '../../core/auth.service';
import { UsuarioService } from '../../core/usuario.service';
import { PerfilUsuarioService } from '../../core/perfil-usuario.service';
import { MeGustaService, MeGustaResponseDTO } from '../../core/megusta.service';
import { MatchService, MatchResponseDTO } from '../../core/match.service';

@Component({
  selector: 'app-perfil',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './perfil.html',
  styleUrl: './perfil.css',
})
export class PerfilComponent implements OnInit {
  user = {
    nombre: '',
    email: '',
  };

  perfil = {
    telefono: '',
    foto: '',
    biografia: '',
  };

  favoritos: MeGustaResponseDTO[] = [];
  solicitudes: MatchResponseDTO[] = [];
  guardadoOk = false;

  constructor(
    private route: ActivatedRoute,
    private usuarioService: UsuarioService,
    private perfilUsuarioService: PerfilUsuarioService,
    private meGustaService: MeGustaService,
    private matchService: MatchService,
    public authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.usuarioService.getById(+id).subscribe({
        next: (u) => {
          this.user.nombre = u.nombre;
          this.user.email = u.correo;
        },
        error: () => {
          this.router.navigate(['/login']);
        }
      });
    }

    this.perfilUsuarioService.getMe().subscribe({
      next: (p) => {
        this.perfil.telefono = p.telefono || '';
        this.perfil.foto = p.foto || '';
        this.perfil.biografia = p.biografia || '';
      },
      error: () => {}
    });

    this.meGustaService.misFavoritos().subscribe({
      next: (data) => { this.favoritos = data; },
      error: () => {}
    });

    this.matchService.mios().subscribe({
      next: (data) => { this.solicitudes = data; },
      error: () => {}
    });
  }

  guardar(): void {
    this.perfilUsuarioService.upsertMe({
      telefono: this.perfil.telefono || undefined,
      foto: this.perfil.foto || undefined,
      biografia: this.perfil.biografia || undefined,
    }).subscribe({
      next: () => {
        this.guardadoOk = true;
        setTimeout(() => { this.guardadoOk = false; }, 3000);
      },
      error: () => {}
    });
  }

  quitarFavorito(idMascota: number): void {
    this.meGustaService.quitar(idMascota).subscribe({
      next: () => {
        this.favoritos = this.favoritos.filter(f => f.idMascota !== idMascota);
      },
      error: () => {}
    });
  }

  cerrarSesion(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}
