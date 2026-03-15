import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { PerfilProtectoraService, PerfilProtectoraEntity } from '../../../core/perfil-protectora.service';

@Component({
  selector: 'app-protectora-perfil',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './protectora-perfil.html',
  styleUrl: './protectora-perfil.css',
})
export class ProtectoraPerfilComponent implements OnInit {
  perfil: PerfilProtectoraEntity = {
    telefono: '',
    foto: '',
    descripcion: '',
    web: '',
    direccion: '',
  };
  guardadoOk = false;
  error = '';

  constructor(private perfilService: PerfilProtectoraService) {}

  ngOnInit(): void {
    this.perfilService.getMe().subscribe({
      next: (p) => {
        this.perfil = {
          telefono: p.telefono || '',
          foto: p.foto || '',
          descripcion: p.descripcion || '',
          web: p.web || '',
          direccion: p.direccion || '',
        };
      },
      error: () => {}
    });
  }

  guardar(): void {
    this.error = '';
    this.perfilService.upsertMe(this.perfil).subscribe({
      next: () => {
        this.guardadoOk = true;
        setTimeout(() => { this.guardadoOk = false; }, 3000);
      },
      error: () => {
        this.error = 'Error al guardar. Inténtalo de nuevo.';
      }
    });
  }
}
