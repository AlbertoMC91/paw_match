import { Routes } from '@angular/router';

import { HomeComponent } from './pages/home/home';
import { LoginComponent } from './pages/login/login';
import { RegisterComponent } from './pages/register/register';
import { MascotasComponent } from './pages/mascotas/mascotas';
import { MascotaDetalleComponent } from './pages/mascota-detalle/mascota-detalle';
import { ContactoComponent } from './pages/contacto/contacto';
import { SobreNosotrosComponent } from './pages/sobre-nosotros/sobre-nosotros';
import { ProtectorasListComponent } from './pages/protectoras-list/protectoras-list';
import { ProtectoraLayoutComponent } from './pages/protectora/protectora-layout/protectora-layout';
import { ProtectoraMascotasComponent } from './pages/protectora/protectora-mascotas/protectora-mascotas';
import { ProtectoraSolicitudesComponent } from './pages/protectora/protectora-solicitudes/protectora-solicitudes';
import { ProtectoraMensajesComponent } from './pages/protectora/protectora-mensajes/protectora-mensajes';
import { ProtectoraNuevaMascotaComponent } from './pages/protectora/protectora-nueva-mascota/protectora-nueva-mascota';
import { ProtectoraEditarMascotaComponent } from './pages/protectora-editar-mascota/protectora-editar-mascota';
import { ProtectoraDashboardComponent } from './pages/protectora/protectora-dashboard/protectora-dashboard';
import { ProtectoraPerfilComponent } from './pages/protectora/protectora-perfil/protectora-perfil';
import { MatchesComponent } from './pages/matches/matches';
import { MeGustaComponent } from './pages/me-gusta/me-gusta';
import { ChatsComponent } from './pages/chats/chats';
import { ChatDetalleComponent } from './pages/chats/chat-detalle/chat-detalle';
import { authGuard, roleGuard, userGuard, noAuthGuard } from './core/auth.guard';

export const routes: Routes = [
  { path: '', component: HomeComponent },

  // Páginas de autenticación — bloqueadas si ya hay sesión activa
  { path: 'login',    component: LoginComponent,    canActivate: [noAuthGuard] },
  { path: 'registro', component: RegisterComponent, canActivate: [noAuthGuard] },

  // Páginas públicas
  { path: 'mascotas',          component: MascotasComponent },
  { path: 'mascotas/:id',      component: MascotaDetalleComponent },
  { path: 'contacto',          component: ContactoComponent },
  { path: 'sobre-nosotros',    component: SobreNosotrosComponent },
  { path: 'protectoras',       component: ProtectorasListComponent },

  // Perfil del adoptante — requiere sesión (cualquier rol)
  {
    path: 'perfil/:id',
    loadComponent: () =>
      import('./pages/perfil/perfil').then(m => m.PerfilComponent),
    canActivate: [authGuard]
  },

  // Páginas exclusivas del adoptante (USER)
  { path: 'matches',            component: MatchesComponent,      canActivate: [authGuard, userGuard] },
  { path: 'me-gusta',          component: MeGustaComponent,      canActivate: [authGuard, userGuard] },
  { path: 'chats',             component: ChatsComponent,        canActivate: [authGuard, userGuard] },
  { path: 'chats/:idMatch',    component: ChatDetalleComponent,  canActivate: [authGuard, userGuard] },

  // Zona protectora — requiere sesión y rol PROTECTORA
  {
    path: 'protectora',
    component: ProtectoraLayoutComponent,
    canActivate: [authGuard, roleGuard],
    children: [
      { path: '',                    component: ProtectoraDashboardComponent },
      { path: 'mascotas',            component: ProtectoraMascotasComponent },
      { path: 'mascotas/nueva',      component: ProtectoraNuevaMascotaComponent },
      { path: 'mascotas/:id/editar', component: ProtectoraEditarMascotaComponent },
      { path: 'solicitudes',         component: ProtectoraSolicitudesComponent },
      { path: 'mensajes',            component: ProtectoraMensajesComponent },
      { path: 'perfil',              component: ProtectoraPerfilComponent },
    ],
  },

  { path: '**', redirectTo: '' },
];
