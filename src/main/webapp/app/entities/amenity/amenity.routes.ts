import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import AmenityResolve from './route/amenity-routing-resolve.service';

const amenityRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/amenity.component').then(m => m.AmenityComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/amenity-detail.component').then(m => m.AmenityDetailComponent),
    resolve: {
      amenity: AmenityResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/amenity-update.component').then(m => m.AmenityUpdateComponent),
    resolve: {
      amenity: AmenityResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/amenity-update.component').then(m => m.AmenityUpdateComponent),
    resolve: {
      amenity: AmenityResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default amenityRoute;
