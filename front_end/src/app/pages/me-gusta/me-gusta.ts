import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MeGustaService, MeGustaResponseDTO } from '../../core/megusta.service';

@Component({
  selector: 'app-me-gusta',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './me-gusta.html',
  styleUrl: './me-gusta.css',
})
export class MeGustaComponent implements OnInit {
  favoritos: MeGustaResponseDTO[] = [];
  cargando = true;

  constructor(private meGustaService: MeGustaService) {}

  ngOnInit(): void {
    this.meGustaService.misFavoritos().subscribe({
      next: (data) => { this.favoritos = data; this.cargando = false; },
      error: () => { this.cargando = false; }
    });
  }
}
