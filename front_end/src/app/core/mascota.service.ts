import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface MascotaResponseDTO {
  idMascota: number;
  idProtectora: number;
  nombreProtectora: string;
  nombre: string;
  especie: string;
  edad?: number;
  tamano: string;
  descripcion?: string;
  foto?: string;
  latitud?: number;
  longitud?: number;
}

@Injectable({ providedIn: 'root' })
export class MascotaService {
  private api = 'http://localhost:8080/api/mascotas';

  constructor(private http: HttpClient) {}

  listar(especie?: string, tamano?: string): Observable<MascotaResponseDTO[]> {
    let params: any = {};
    if (especie) params['especie'] = especie;
    if (tamano) params['tamano'] = tamano;
    return this.http.get<MascotaResponseDTO[]>(this.api, { params });
  }

  getById(id: number): Observable<MascotaResponseDTO> {
    return this.http.get<MascotaResponseDTO>(`${this.api}/${id}`);
  }

  listarPorProtectora(idProtectora: number): Observable<MascotaResponseDTO[]> {
    return this.http.get<MascotaResponseDTO[]>(`${this.api}/protectora/${idProtectora}`);
  }

  crear(data: any): Observable<MascotaResponseDTO> {
    return this.http.post<MascotaResponseDTO>(this.api, data);
  }

  actualizar(id: number, data: any): Observable<MascotaResponseDTO> {
    return this.http.put<MascotaResponseDTO>(`${this.api}/${id}`, data);
  }

  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.api}/${id}`);
  }
}
