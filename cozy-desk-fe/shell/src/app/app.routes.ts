import { NxWelcome } from './nx-welcome';
import { Route } from '@angular/router';
import { inject } from '@angular/core';
import { AuthStore } from '@org/shared-auth';

const requireAuth = () => {
  const auth = inject(AuthStore);
  console.log(auth.token);
  return auth.token ? true : false;
};

export const appRoutes: Route[] = [
  { path: '', pathMatch: 'full', redirectTo: 'todo_fe' },
  {
    path: 'todo_fe',
    canMatch: [requireAuth],
    loadChildren: () => import('todo_fe/Routes').then((m) => m!.remoteRoutes),
  },
  {
    path: 'auth',
    loadChildren: () => import('auth/Routes').then((m) => m!.remoteRoutes),
  },
  { path: '**', redirectTo: 'auth' },
  // {
  //   path: '',
  //   component: NxWelcome,
  // },
];
