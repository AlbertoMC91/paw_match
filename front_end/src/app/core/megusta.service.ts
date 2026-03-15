import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface MeGustaResponseDTO {
  idMeGusta: number;
  idMascota: number;
  nombreMascota: string;
  fotoMascota?: string;
  fecha: string;
}

@Injectable({ providedIn: 'root' })
export class MeGustaService {
  private api = 'http://localhost:8080/api/me-gusta';

  constructor(private http: HttpClient) {}

  dar(idMascota: number): Observable<void> {
    return this.http.post<void>(`${this.api}/${idMascota}`, {});
  }

  quitar(idMascota: number): Observable<void> {
    return this.http.delete<void>(`${this.api}/${idMascota}`);
  }

  misFavoritos(): Observable<MeGustaResponseDTO[]> {
    return this.http.get<MeGustaResponseDTO[]>(`${this.api}/mis-favoritos`);
  }

  check(idMascota: number): Observable<{ liked: boolean }> {
    return this.http.get<{ liked: boolean }>(`${this.api}/check/${idMascota}`);
  }
}
