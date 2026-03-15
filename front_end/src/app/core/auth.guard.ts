import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';

/** Requiere sesión activa. Sin token → /login */
export const authGuard: CanActivateFn = () => {
  const router = inject(Router);
  if (localStorage.getItem('token')) {
    return true;
  }
  router.navigate(['/login']);
  return false;
};

/** Requiere rol PROTECTORA. Otro rol → / */
export const roleGuard: CanActivateFn = () => {
  const router = inject(Router);
  if (localStorage.getItem('rol') === 'PROTECTORA') {
    return true;
  }
  router.navigate(['/']);
  return false;
};

/** Requiere rol USER. PROTECTORA → /protectora | sin sesión → /login */
export const userGuard: CanActivateFn = () => {
  const router = inject(Router);
  const token = localStorage.getItem('token');
  const rol = localStorage.getItem('rol');
  if (!token) {
    router.navigate(['/login']);
    return false;
  }
  if (rol === 'PROTECTORA') {
    router.navigate(['/protectora']);
    return false;
  }
  return true;
};

/** Bloquea /login y /registro si ya hay sesión activa. */
export const noAuthGuard: CanActivateFn = () => {
  const router = inject(Router);
  const token = localStorage.getItem('token');
  if (!token) {
    return true;
  }
  if (localStorage.getItem('rol') === 'PROTECTORA') {
    router.navigate(['/protectora']);
  } else {
    router.navigate(['/']);
  }
  return false;
};
