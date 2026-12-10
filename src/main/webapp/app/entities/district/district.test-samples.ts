import { IDistrict, NewDistrict } from './district.model';

export const sampleWithRequiredData: IDistrict = {
  id: 30438,
  name: 'happily oof before',
};

export const sampleWithPartialData: IDistrict = {
  id: 7522,
  name: 'gosh phew',
};

export const sampleWithFullData: IDistrict = {
  id: 32750,
  name: 'hopeful difficult',
};

export const sampleWithNewData: NewDistrict = {
  name: 'joshingly',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
