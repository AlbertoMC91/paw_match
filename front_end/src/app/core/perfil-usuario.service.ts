import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface PerfilUsuarioResponse {
  idPerfil: number;
  idUsuario: number;
  nombreUsuario: string;
  telefono?: string;
  foto?: string;
  biografia?: string;
}

@Injectable({ providedIn: 'root' })
export class PerfilUsuarioService {
  private api = 'http://localhost:8080/api/perfil-usuario';

  constructor(private http: HttpClient) {}

  getMe(): Observable<PerfilUsuarioResponse> {
    return this.http.get<PerfilUsuarioResponse>(`${this.api}/me`);
  }

  upsertMe(data: { telefono?: string; foto?: string; biografia?: string }): Observable<PerfilUsuarioResponse> {
    return this.http.put<PerfilUsuarioResponse>(`${this.api}/me`, data);
  }
}
