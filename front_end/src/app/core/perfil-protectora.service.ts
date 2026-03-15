import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface PerfilProtectoraEntity {
  idPerfil?: number;
  telefono?: string;
  foto?: string;
  descripcion?: string;
  web?: string;
  direccion?: string;
}

@Injectable({ providedIn: 'root' })
export class PerfilProtectoraService {
  private api = 'http://localhost:8080/api/perfil-protectora';

  constructor(private http: HttpClient) {}

  getMe(): Observable<PerfilProtectoraEntity> {
    return this.http.get<PerfilProtectoraEntity>(`${this.api}/me`);
  }

  upsertMe(data: PerfilProtectoraEntity): Observable<PerfilProtectoraEntity> {
    return this.http.put<PerfilProtectoraEntity>(`${this.api}/me`, data);
  }

  getById(idProtectora: number): Observable<PerfilProtectoraEntity> {
    return this.http.get<PerfilProtectoraEntity>(`${this.api}/${idProtectora}`);
  }
}
