import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { MatchService, MatchResponseDTO } from '../../../core/match.service';

@Component({
  selector: 'app-protectora-solicitudes',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './protectora-solicitudes.html',
  styleUrl: './protectora-solicitudes.css',
})
export class ProtectoraSolicitudesComponent implements OnInit {
  solicitudes: MatchResponseDTO[] = [];

  constructor(private matchService: MatchService, private router: Router) {}

  ngOnInit(): void {
    this.matchService.recibidos().subscribe({
      next: (data) => { this.solicitudes = data; },
      error: () => {}
    });
  }

  marcarLeido(idMatch: number): void {
    this.matchService.marcarLeido(idMatch).subscribe({
      next: () => {
        const s = this.solicitudes.find(x => x.idMatch === idMatch);
        if (s) s.leido = true;
      },
      error: () => {}
    });
  }

  contactar(idMatch: number): void {
    this.router.navigate(['/protectora/mensajes'], { queryParams: { idMatch } });
  }
}
