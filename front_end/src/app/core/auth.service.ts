import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { tap } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class AuthService {

  private api = 'http://localhost:8080/api/auth';

  constructor(private http: HttpClient) {}

  login(correo: string, contrasena: string) {
    return this.http.post<any>(`${this.api}/login`, {
      correo,
      contrasena
    }).pipe(
      tap(res => {
        localStorage.setItem('token', res.token);
        localStorage.setItem('rol', res.rol);
        localStorage.setItem('idCuenta', res.idCuenta);
        localStorage.setItem('idUsuario', res.idUsuario);
        localStorage.setItem('idProtectora', res.idProtectora);
      })
    );
  }

  register(nombre: string, correo: string, contrasena: string, rol: string) {
    return this.http.post<any>(`${this.api}/register`, {
      nombre,
      correo,
      contrasena,
      rol
    }).pipe(
      tap(res => {
        localStorage.setItem('token', res.token);
        localStorage.setItem('rol', res.rol);
        localStorage.setItem('idCuenta', res.idCuenta);
        localStorage.setItem('idUsuario', res.idUsuario);
        localStorage.setItem('idProtectora', res.idProtectora);
      })
    );
  }

  logout() {
    localStorage.clear();
  }

  isLoggedIn(): boolean {
    return !!localStorage.getItem('token');
  }

  getRole(): string | null {
    return localStorage.getItem('rol');
  }

  getIdUsuario(): string | null {
    return localStorage.getItem('idUsuario');
  }

  getIdProtectora(): string | null {
    return localStorage.getItem('idProtectora');
  }
}
