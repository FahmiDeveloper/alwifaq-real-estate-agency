import dayjs from 'dayjs/esm';

import { IProperty, NewProperty } from './property.model';

export const sampleWithRequiredData: IProperty = {
  id: 18751,
  title: 'justly',
  offerType: 'RENTAL',
  propertyType: 'VILLA',
  price: 29643.19,
  publicationStatus: 'DRAFT',
  availabilityStatus: 'RESERVED',
  featured: false,
  viewCount: 6147,
  createdAt: dayjs('2026-12-09T19:44'),
};

export const sampleWithPartialData: IProperty = {
  id: 23009,
  reference: 'under immediately',
  title: 'psst yearningly',
  description: '../fake-data/blob/hipster.txt',
  offerType: 'RENTAL',
  propertyType: 'SHOP',
  price: 20072.75,
  bedroomCount: 28205,
  longitude: 94.1,
  publicationStatus: 'DRAFT',
  availabilityStatus: 'SOLD',
  featured: false,
  viewCount: 17943,
  createdAt: dayjs('2026-12-10T10:49'),
  updatedAt: dayjs('2026-12-10T06:08'),
};

export const sampleWithFullData: IProperty = {
  id: 8934,
  reference: 'rigidly brightly mmm',
  title: 'proliferate',
  description: '../fake-data/blob/hipster.txt',
  offerType: 'RENTAL',
  propertyType: 'VILLA',
  price: 3807.08,
  area: 5832.71,
  bedroomCount: 20574,
  address: 'but',
  latitude: 26.93,
  longitude: -115.63,
  publicationStatus: 'HIDDEN',
  availabilityStatus: 'AVAILABLE',
  featured: false,
  viewCount: 9783,
  createdAt: dayjs('2026-12-10T00:48'),
  publishedAt: dayjs('2026-12-10T13:11'),
  updatedAt: dayjs('2026-12-10T10:07'),
};

export const sampleWithNewData: NewProperty = {
  title: 'basket bouncy goose',
  offerType: 'RENTAL',
  propertyType: 'RESIDENTIAL_LAND',
  price: 23501.94,
  publicationStatus: 'DRAFT',
  availabilityStatus: 'RENTED',
  featured: false,
  viewCount: 9014,
  createdAt: dayjs('2026-12-09T22:13'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
