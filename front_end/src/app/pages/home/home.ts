import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MascotaService, MascotaResponseDTO } from '../../core/mascota.service';
import { AuthService } from '../../core/auth.service';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class HomeComponent implements OnInit {
  destacadas: MascotaResponseDTO[] = [];

  constructor(
    private mascotaService: MascotaService,
    public auth: AuthService
  ) {}

  ngOnInit(): void {
    // Las mascotas destacadas solo se necesitan en la vista pública y de adoptante
    if (!this.isProtectora()) {
      this.mascotaService.listar().subscribe({
        next: (mascotas) => { this.destacadas = mascotas.slice(0, 3); },
        error: () => { this.destacadas = []; }
      });
    }
  }

  isLoggedIn(): boolean   { return this.auth.isLoggedIn(); }
  isUser(): boolean       { return this.auth.getRole() === 'USER'; }
  isProtectora(): boolean { return this.auth.getRole() === 'PROTECTORA'; }
}
