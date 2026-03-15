import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface MatchResponseDTO {
  idMatch: number;
  fechaMatch: string;
  leido: boolean;
  idMascota: number;
  nombreMascota: string;
  fotoMascota?: string;
  idUsuario: number;
  nombreUsuario: string;
  correoUsuario: string;
}

@Injectable({ providedIn: 'root' })
export class MatchService {
  private api = 'http://localhost:8080/api/matches';

  constructor(private http: HttpClient) {}

  crear(idMascota: number): Observable<MatchResponseDTO> {
    return this.http.post<MatchResponseDTO>(`${this.api}/${idMascota}`, {});
  }

  mios(): Observable<MatchResponseDTO[]> {
    return this.http.get<MatchResponseDTO[]>(`${this.api}/mios`);
  }

  recibidos(): Observable<MatchResponseDTO[]> {
    return this.http.get<MatchResponseDTO[]>(`${this.api}/recibidos`);
  }

  marcarLeido(idMatch: number): Observable<void> {
    return this.http.patch<void>(`${this.api}/${idMatch}/leido`, {});
  }

  check(idMascota: number): Observable<{ matched: boolean; idMatch: number | null }> {
    return this.http.get<{ matched: boolean; idMatch: number | null }>(`${this.api}/check/${idMascota}`);
  }

  countNoLeidos(): Observable<number> {
    return this.http.get<number>(`${this.api}/recibidos/no-leidos/count`);
  }
}
