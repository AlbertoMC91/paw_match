import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface ProtectoraDTO {
  idProtectora: number;
  nombre: string;
  correo: string;
}

@Injectable({ providedIn: 'root' })
export class ProtectoraService {
  private api = 'http://localhost:8080/api/protectoras';

  constructor(private http: HttpClient) {}

  listar(): Observable<ProtectoraDTO[]> {
    return this.http.get<ProtectoraDTO[]>(this.api);
  }

  getById(id: number): Observable<ProtectoraDTO> {
    return this.http.get<ProtectoraDTO>(`${this.api}/${id}`);
  }
}
