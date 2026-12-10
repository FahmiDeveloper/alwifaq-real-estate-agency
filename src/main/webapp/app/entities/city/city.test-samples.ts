import { ICity, NewCity } from './city.model';

export const sampleWithRequiredData: ICity = {
  id: 3502,
  name: 'source gah',
};

export const sampleWithPartialData: ICity = {
  id: 29935,
  name: 'aircraft',
};

export const sampleWithFullData: ICity = {
  id: 23718,
  name: 'beneath upbeat',
};

export const sampleWithNewData: NewCity = {
  name: 'regarding plastic',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
