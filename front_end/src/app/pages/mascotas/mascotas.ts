import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { MascotaService, MascotaResponseDTO } from '../../core/mascota.service';

@Component({
  selector: 'app-mascotas',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './mascotas.html',
  styleUrl: './mascotas.css',
})
export class MascotasComponent implements OnInit {
  mascotas: MascotaResponseDTO[] = [];
  especie = '';
  tamano = '';

  constructor(private mascotaService: MascotaService) {}

  ngOnInit(): void {
    this.filtrar();
  }

  filtrar(): void {
    this.mascotaService.listar(this.especie || undefined, this.tamano || undefined).subscribe({
      next: (data) => { this.mascotas = data; },
      error: () => { this.mascotas = []; }
    });
  }
}
