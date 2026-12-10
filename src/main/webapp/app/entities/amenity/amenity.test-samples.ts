import { IAmenity, NewAmenity } from './amenity.model';

export const sampleWithRequiredData: IAmenity = {
  id: 3007,
  label: 'after',
};

export const sampleWithPartialData: IAmenity = {
  id: 21592,
  label: 'quarrelsome properly provided',
};

export const sampleWithFullData: IAmenity = {
  id: 4446,
  label: 'square',
};

export const sampleWithNewData: NewAmenity = {
  label: 'modulo',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
