import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MatchService, MatchResponseDTO } from '../../core/match.service';

@Component({
  selector: 'app-matches',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './matches.html',
  styleUrl: './matches.css',
})
export class MatchesComponent implements OnInit {
  matches: MatchResponseDTO[] = [];
  cargando = true;

  constructor(private matchService: MatchService) {}

  ngOnInit(): void {
    this.matchService.mios().subscribe({
      next: (data) => { this.matches = data; this.cargando = false; },
      error: () => { this.cargando = false; }
    });
  }
}
