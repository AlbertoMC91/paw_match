import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MatchService } from '../../../core/match.service';

@Component({
  selector: 'app-protectora-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './protectora-dashboard.html',
  styleUrl: './protectora-dashboard.css',
})
export class ProtectoraDashboardComponent implements OnInit {
  noLeidos = 0;

  constructor(private matchService: MatchService) {}

  ngOnInit(): void {
    this.matchService.countNoLeidos().subscribe({
      next: (count) => { this.noLeidos = count; },
      error: () => {}
    });
  }
}
