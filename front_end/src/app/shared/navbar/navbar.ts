import { Component } from '@angular/core';
import { RouterLink, RouterLinkActive, Router } from '@angular/router';
import { AuthService } from '../../core/auth.service';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [RouterLink, RouterLinkActive],
  templateUrl: './navbar.html',
  styleUrl: './navbar.css',
})
export class NavbarComponent {
  menuOpen = false;

  constructor(public auth: AuthService, private router: Router) {}

  isLoggedIn(): boolean {
    return this.auth.isLoggedIn();
  }

  isUser(): boolean {
    return this.auth.getRole() === 'USER';
  }

  isProtectora(): boolean {
    return this.auth.getRole() === 'PROTECTORA';
  }

  getPerfilLink(): string {
    const id = this.auth.getIdUsuario();
    return id ? `/perfil/${id}` : '/perfil/0';
  }

  toggleMenu(): void { this.menuOpen = !this.menuOpen; }
  closeMenu(): void { this.menuOpen = false; }

  logout(): void {
    this.closeMenu();
    this.auth.logout();
    this.router.navigate(['/']);
  }
}
