import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import InquiryResolve from './route/inquiry-routing-resolve.service';

const inquiryRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/inquiry.component').then(m => m.InquiryComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/inquiry-detail.component').then(m => m.InquiryDetailComponent),
    resolve: {
      inquiry: InquiryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/inquiry-update.component').then(m => m.InquiryUpdateComponent),
    resolve: {
      inquiry: InquiryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/inquiry-update.component').then(m => m.InquiryUpdateComponent),
    resolve: {
      inquiry: InquiryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default inquiryRoute;
