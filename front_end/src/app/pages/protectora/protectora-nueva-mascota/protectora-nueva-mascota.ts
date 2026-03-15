import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { MascotaService } from '../../../core/mascota.service';

@Component({
  selector: 'app-protectora-nueva-mascota',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './protectora-nueva-mascota.html',
  styleUrl: './protectora-nueva-mascota.css',
})
export class ProtectoraNuevaMascotaComponent {
  nombre = '';
  especie = 'Perro';
  edad: number | null = null;
  tamano = 'MEDIANO';
  descripcion = '';
  foto = '';
  error = '';

  constructor(private mascotaService: MascotaService, private router: Router) {}

  guardar(): void {
    if (!this.nombre.trim() || !this.especie.trim() || !this.tamano) {
      this.error = 'Nombre, especie y tamaño son obligatorios.';
      return;
    }
    this.error = '';
    this.mascotaService.crear({
      nombre: this.nombre,
      especie: this.especie,
      edad: this.edad ?? undefined,
      tamano: this.tamano,
      descripcion: this.descripcion || undefined,
      foto: this.foto || undefined,
    }).subscribe({
      next: () => {
        this.router.navigate(['/protectora/mascotas']);
      },
      error: () => {
        this.error = 'Error al guardar la mascota. Inténtalo de nuevo.';
      }
    });
  }
}
