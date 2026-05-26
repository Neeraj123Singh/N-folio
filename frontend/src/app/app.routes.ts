import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', pathMatch: 'full', loadComponent: () => import('./pages/home/home.component').then((m) => m.HomeComponent) },
  { path: 'projects', loadComponent: () => import('./pages/projects/projects.component').then((m) => m.ProjectsComponent) },
  { path: 'projects/:slug', loadComponent: () => import('./pages/project-detail/project-detail.component').then((m) => m.ProjectDetailComponent) },
  { path: 'opensource', loadComponent: () => import('./pages/oss/oss.component').then((m) => m.OssComponent) },
  { path: 'services', loadComponent: () => import('./pages/services-page/services-page.component').then((m) => m.ServicesPageComponent) },
  { path: 'tools', loadComponent: () => import('./pages/tools/tools-page.component').then((m) => m.ToolsPageComponent) },
  { path: 'contact', loadComponent: () => import('./pages/contact/contact-page.component').then((m) => m.ContactPageComponent) },
  { path: 'terms', loadComponent: () => import('./pages/terms/terms-page.component').then((m) => m.TermsPageComponent) },
  { path: 'experience-game', loadComponent: () => import('./pages/experience-game/experience-game.component').then((m) => m.ExperienceGameComponent) },
  { path: 'admin/login', loadComponent: () => import('./pages/admin-login/admin-login.component').then((m) => m.AdminLoginComponent) },
  { path: '**', redirectTo: '' },
];
