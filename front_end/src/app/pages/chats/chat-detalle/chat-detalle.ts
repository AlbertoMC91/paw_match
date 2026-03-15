import { Component, OnInit, AfterViewChecked, ViewChild, ElementRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink, ActivatedRoute } from '@angular/router';
import { MensajeService, MensajeResponseDTO } from '../../../core/mensaje.service';

@Component({
  selector: 'app-chat-detalle',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './chat-detalle.html',
  styleUrl: './chat-detalle.css',
})
export class ChatDetalleComponent implements OnInit, AfterViewChecked {
  @ViewChild('mensajesRef') mensajesRef!: ElementRef<HTMLDivElement>;

  idMatch!: number;
  mensajes: MensajeResponseDTO[] = [];
  texto = '';
  cargando = true;
  enviando = false;
  private scrollPendiente = false;

  constructor(
    private route: ActivatedRoute,
    private mensajeService: MensajeService,
  ) {}

  ngOnInit(): void {
    this.idMatch = +this.route.snapshot.paramMap.get('idMatch')!;
    this.cargarMensajes();
  }

  ngAfterViewChecked(): void {
    if (this.scrollPendiente) {
      this.scrollAlFinal();
      this.scrollPendiente = false;
    }
  }

  cargarMensajes(): void {
    this.mensajeService.ultimos(this.idMatch).subscribe({
      next: (data) => {
        this.mensajes = data;
        this.cargando = false;
        this.scrollPendiente = true;
      },
      error: () => { this.cargando = false; }
    });
  }

  enviar(): void {
    const txt = this.texto.trim();
    if (!txt || this.enviando) return;
    this.enviando = true;
    this.mensajeService.enviar(this.idMatch, txt).subscribe({
      next: (msg) => {
        this.mensajes.push(msg);
        this.texto = '';
        this.enviando = false;
        this.scrollPendiente = true;
      },
      error: () => { this.enviando = false; }
    });
  }

  private scrollAlFinal(): void {
    const el = this.mensajesRef?.nativeElement;
    if (el) el.scrollTop = el.scrollHeight;
  }
}
