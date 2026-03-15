import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink, Router } from '@angular/router';
import { AuthService } from '../../core/auth.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './register.html',
  styleUrl: './register.css',
})
export class RegisterComponent {

  nombre = '';
  correo = '';
  contrasena = '';
  confirmarContrasena = '';
  rol = 'USER';

  constructor(private authService: AuthService, private router: Router) {}

  register(): void {
    if (this.contrasena !== this.confirmarContrasena) {
      alert('Las contraseñas no coinciden');
      return;
    }

    this.authService.register(this.nombre, this.correo, this.contrasena, this.rol)
      .subscribe({
        next: (res) => {
          if (res.rol === 'PROTECTORA') {
            this.router.navigate(['/protectora']);
          } else {
            this.router.navigate(['/perfil', res.idUsuario]);
          }
        },
        error: (err) => {
          alert(err.error?.message || 'Error al registrarse');
        }
      });
  }
}
