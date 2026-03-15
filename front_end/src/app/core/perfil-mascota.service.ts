import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface PerfilMascotaResponse {
  idPerfil?: number;
  historia?: string;
  vacunado?: boolean;
  esterilizado?: boolean;
  requisitosAdopcion?: string;
  sociableConPerros?: boolean;
  sociableConGatos?: boolean;
  sociableConNinos?: boolean;
}

@Injectable({ providedIn: 'root' })
export class PerfilMascotaService {
  private api = 'http://localhost:8080/api/perfil-mascota';

  constructor(private http: HttpClient) {}

  getByMascota(idMascota: number): Observable<PerfilMascotaResponse> {
    return this.http.get<PerfilMascotaResponse>(`${this.api}/mascota/${idMascota}`);
  }

  upsert(idMascota: number, data: PerfilMascotaResponse): Observable<PerfilMascotaResponse> {
    return this.http.put<PerfilMascotaResponse>(`${this.api}/mascota/${idMascota}`, data);
  }
}
