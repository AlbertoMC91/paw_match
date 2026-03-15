import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class UsuarioService {

  private api = 'http://localhost:8080/api/usuarios';

  constructor(private http: HttpClient) {}

  getById(id: number): Observable<{ idUsuario: number; correo: string; nombre: string }> {
    return this.http.get<{ idUsuario: number; correo: string; nombre: string }>(`${this.api}/${id}`);
  }
}
