import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink, Router } from '@angular/router';
import { AuthService } from '../../core/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './login.html',
  styleUrls: ['./login.css']
})
export class LoginComponent {

  correo: string = '';
  contrasena: string = '';

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  login(): void {
    this.authService.login(this.correo, this.contrasena)
      .subscribe({
        next: (res) => {
          if (res.rol === 'PROTECTORA') {
            this.router.navigate(['/protectora']);
          } else {
            this.router.navigate(['/perfil', res.idUsuario]);
          }
        },
        error: (err) => {
          alert(err.error?.error || 'Correo o contraseña incorrectos');
        }
      });
  }
}
