import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class NotificacionService {
  private api = 'http://localhost:8080/api/notificaciones';

  constructor(private http: HttpClient) {}

  count(): Observable<{ total: number; noLeidas: number }> {
    return this.http.get<{ total: number; noLeidas: number }>(`${this.api}/count`);
  }

  leer(id: number): Observable<void> {
    return this.http.patch<void>(`${this.api}/${id}/leer`, {});
  }
}
