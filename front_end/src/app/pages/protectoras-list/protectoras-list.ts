import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ProtectoraService, ProtectoraDTO } from '../../core/protectora.service';
import { MascotaService, MascotaResponseDTO } from '../../core/mascota.service';

@Component({
  selector: 'app-protectoras-list',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './protectoras-list.html',
  styleUrl: './protectoras-list.css'
})
export class ProtectorasListComponent implements OnInit {
  protectoras: ProtectoraDTO[] = [];
  mascotasFiltradas: MascotaResponseDTO[] = [];
  protectoraSeleccionada: number | null = null;

  constructor(
    private protectoraService: ProtectoraService,
    private mascotaService: MascotaService
  ) {}

  ngOnInit(): void {
    this.protectoraService.listar().subscribe({
      next: (data) => { this.protectoras = data; },
      error: () => {}
    });
  }

  seleccionarProtectora(id: number): void {
    this.protectoraSeleccionada = id;
    this.mascotaService.listarPorProtectora(id).subscribe({
      next: (data) => { this.mascotasFiltradas = data; },
      error: () => { this.mascotasFiltradas = []; }
    });
  }
}
