import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { AuthService } from '../../../core/auth.service';
import { MascotaService, MascotaResponseDTO } from '../../../core/mascota.service';

@Component({
  selector: 'app-protectora-mascotas',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './protectora-mascotas.html',
  styleUrl: './protectora-mascotas.css',
})
export class ProtectoraMascotasComponent implements OnInit {
  mascotas: MascotaResponseDTO[] = [];

  constructor(
    private mascotaService: MascotaService,
    private auth: AuthService
  ) {}

  ngOnInit(): void {
    const idProtectora = Number(this.auth.getIdProtectora());
    if (idProtectora) {
      this.mascotaService.listarPorProtectora(idProtectora).subscribe({
        next: (data) => { this.mascotas = data; },
        error: () => {}
      });
    }
  }

  eliminar(id: number): void {
    this.mascotaService.eliminar(id).subscribe({
      next: () => {
        this.mascotas = this.mascotas.filter(m => m.idMascota !== id);
      },
      error: () => {}
    });
  }
}
