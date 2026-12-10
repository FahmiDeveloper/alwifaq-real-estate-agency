import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import AgencyInfoResolve from './route/agency-info-routing-resolve.service';

const agencyInfoRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/agency-info.component').then(m => m.AgencyInfoComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/agency-info-detail.component').then(m => m.AgencyInfoDetailComponent),
    resolve: {
      agencyInfo: AgencyInfoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/agency-info-update.component').then(m => m.AgencyInfoUpdateComponent),
    resolve: {
      agencyInfo: AgencyInfoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/agency-info-update.component').then(m => m.AgencyInfoUpdateComponent),
    resolve: {
      agencyInfo: AgencyInfoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default agencyInfoRoute;
