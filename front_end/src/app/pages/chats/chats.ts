import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ChatService, MatchInboxDTO } from '../../core/chat.service';

@Component({
  selector: 'app-chats',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './chats.html',
  styleUrl: './chats.css',
})
export class ChatsComponent implements OnInit {
  conversaciones: MatchInboxDTO[] = [];
  cargando = true;

  constructor(private chatService: ChatService) {}

  ngOnInit(): void {
    this.chatService.inbox().subscribe({
      next: (data) => { this.conversaciones = data; this.cargando = false; },
      error: () => { this.cargando = false; }
    });
  }
}
