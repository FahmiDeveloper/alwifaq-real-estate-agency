import { Routes } from '@angular/router';

const routes: Routes = [
  {
    path: 'authority',
    data: { pageTitle: 'alwifaqRealEstateAgencyApp.adminAuthority.home.title' },
    loadChildren: () => import('./admin/authority/authority.routes'),
  },
  {
    path: 'city',
    data: { pageTitle: 'alwifaqRealEstateAgencyApp.city.home.title' },
    loadChildren: () => import('./city/city.routes'),
  },
  {
    path: 'district',
    data: { pageTitle: 'alwifaqRealEstateAgencyApp.district.home.title' },
    loadChildren: () => import('./district/district.routes'),
  },
  {
    path: 'amenity',
    data: { pageTitle: 'alwifaqRealEstateAgencyApp.amenity.home.title' },
    loadChildren: () => import('./amenity/amenity.routes'),
  },
  {
    path: 'property',
    data: { pageTitle: 'alwifaqRealEstateAgencyApp.property.home.title' },
    loadChildren: () => import('./property/property.routes'),
  },
  {
    path: 'media',
    data: { pageTitle: 'alwifaqRealEstateAgencyApp.media.home.title' },
    loadChildren: () => import('./media/media.routes'),
  },
  {
    path: 'client',
    data: { pageTitle: 'alwifaqRealEstateAgencyApp.client.home.title' },
    loadChildren: () => import('./client/client.routes'),
  },
  {
    path: 'inquiry',
    data: { pageTitle: 'alwifaqRealEstateAgencyApp.inquiry.home.title' },
    loadChildren: () => import('./inquiry/inquiry.routes'),
  },
  {
    path: 'agency-info',
    data: { pageTitle: 'alwifaqRealEstateAgencyApp.agencyInfo.home.title' },
    loadChildren: () => import('./agency-info/agency-info.routes'),
  },
  /* jhipster-needle-add-entity-route - JHipster will add entity modules routes here */
];

export default routes;
