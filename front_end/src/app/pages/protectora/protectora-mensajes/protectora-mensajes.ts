import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { ChatService, MatchInboxDTO } from '../../../core/chat.service';
import { MensajeService, MensajeResponseDTO } from '../../../core/mensaje.service';

@Component({
  selector: 'app-protectora-mensajes',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './protectora-mensajes.html',
  styleUrl: './protectora-mensajes.css',
})
export class ProtectoraMensajesComponent implements OnInit {
  conversaciones: MatchInboxDTO[] = [];
  selectedId: number | null = null;
  mensajes: MensajeResponseDTO[] = [];

  constructor(
    private chatService: ChatService,
    private mensajeService: MensajeService,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    this.chatService.inbox().subscribe({
      next: (data) => {
        this.conversaciones = data;
        const idMatchParam = this.route.snapshot.queryParamMap.get('idMatch');
        if (idMatchParam) {
          this.select(Number(idMatchParam));
        } else if (data.length > 0) {
          this.select(data[0].idMatch);
        }
      },
      error: () => {}
    });
  }

  select(idMatch: number): void {
    this.selectedId = idMatch;
    this.mensajeService.ultimos(idMatch).subscribe({
      next: (data) => { this.mensajes = data; },
      error: () => { this.mensajes = []; }
    });
  }

  get convo(): MatchInboxDTO | undefined {
    return this.conversaciones.find(c => c.idMatch === this.selectedId);
  }

  enviar(input: HTMLInputElement): void {
    const texto = (input.value || '').trim();
    if (!texto || this.selectedId === null) return;

    this.mensajeService.enviar(this.selectedId, texto).subscribe({
      next: (msg) => {
        this.mensajes.push(msg);
        const c = this.conversaciones.find(x => x.idMatch === this.selectedId);
        if (c) {
          c.ultimoTexto = texto;
          c.ultimaFecha = msg.fecha;
        }
        input.value = '';
        input.focus();
      },
      error: () => {}
    });
  }
}
