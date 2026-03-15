import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { MascotaService } from '../../core/mascota.service';
import { PerfilMascotaService, PerfilMascotaResponse } from '../../core/perfil-mascota.service';

@Component({
  selector: 'app-protectora-editar-mascota',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './protectora-editar-mascota.html',
  styleUrl: './protectora-editar-mascota.css',
})
export class ProtectoraEditarMascotaComponent implements OnInit {
  id = 0;
  error = '';
  guardadoOk = false;

  mascota = {
    nombre: '',
    especie: 'Perro',
    edad: 0,
    tamano: 'MEDIANO',
    descripcion: '',
    foto: '',
  };

  perfilMascota: PerfilMascotaResponse = {
    historia: '',
    vacunado: false,
    esterilizado: false,
    requisitosAdopcion: '',
    sociableConPerros: false,
    sociableConGatos: false,
    sociableConNinos: false,
  };

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private mascotaService: MascotaService,
    private perfilMascotaService: PerfilMascotaService
  ) {}

  ngOnInit(): void {
    this.id = Number(this.route.snapshot.paramMap.get('id')) || 0;
    if (this.id) {
      this.mascotaService.getById(this.id).subscribe({
        next: (m) => {
          this.mascota.nombre = m.nombre;
          this.mascota.especie = m.especie;
          this.mascota.edad = m.edad ?? 0;
          this.mascota.tamano = m.tamano;
          this.mascota.descripcion = m.descripcion || '';
          this.mascota.foto = m.foto || '';
        },
        error: () => {}
      });

      this.perfilMascotaService.getByMascota(this.id).subscribe({
        next: (p) => {
          this.perfilMascota = { ...this.perfilMascota, ...p };
        },
        error: () => {}
      });
    }
  }

  guardar(): void {
    if (!this.mascota.nombre.trim() || !this.mascota.especie.trim() || !this.mascota.tamano) {
      this.error = 'Nombre, especie y tamaño son obligatorios.';
      return;
    }
    this.error = '';

    this.mascotaService.actualizar(this.id, {
      nombre: this.mascota.nombre,
      especie: this.mascota.especie,
      edad: this.mascota.edad || undefined,
      tamano: this.mascota.tamano,
      descripcion: this.mascota.descripcion || undefined,
      foto: this.mascota.foto || undefined,
    }).subscribe({
      next: () => {
        this.perfilMascotaService.upsert(this.id, this.perfilMascota).subscribe({
          next: () => {
            this.guardadoOk = true;
            setTimeout(() => {
              this.router.navigate(['/protectora/mascotas']);
            }, 1000);
          },
          error: () => {
            this.guardadoOk = true;
            setTimeout(() => {
              this.router.navigate(['/protectora/mascotas']);
            }, 1000);
          }
        });
      },
      error: () => {
        this.error = 'Error al guardar. Inténtalo de nuevo.';
      }
    });
  }
}
