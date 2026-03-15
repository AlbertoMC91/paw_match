import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface MatchInboxDTO {
  idMatch: number;
  fechaMatch: string;
  idMascota: number;
  nombreMascota: string;
  fotoMascota?: string;
  idUsuario: number;
  nombreUsuario: string;
  ultimoTexto?: string;
  ultimaFecha?: string;
  noLeidos: number;
}

@Injectable({ providedIn: 'root' })
export class ChatService {
  private api = 'http://localhost:8080/api/chats';

  constructor(private http: HttpClient) {}

  inbox(): Observable<MatchInboxDTO[]> {
    return this.http.get<MatchInboxDTO[]>(`${this.api}/inbox`);
  }
}
