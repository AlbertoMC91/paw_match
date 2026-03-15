import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface MensajeResponseDTO {
  idMensaje: number;
  texto: string;
  emisor: 'USER' | 'PROTECTORA';
  fecha: string;
}

@Injectable({ providedIn: 'root' })
export class MensajeService {
  private api = 'http://localhost:8080/api/matches';

  constructor(private http: HttpClient) {}

  ultimos(idMatch: number): Observable<MensajeResponseDTO[]> {
    return this.http.get<MensajeResponseDTO[]>(`${this.api}/${idMatch}/mensajes/ultimos`);
  }

  enviar(idMatch: number, texto: string): Observable<MensajeResponseDTO> {
    return this.http.post<MensajeResponseDTO>(`${this.api}/${idMatch}/mensajes`, { texto });
  }
}
