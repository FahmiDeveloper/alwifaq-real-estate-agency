import { IAgencyInfo, NewAgencyInfo } from './agency-info.model';

export const sampleWithRequiredData: IAgencyInfo = {
  id: 28081,
  name: 'bogus abaft below',
};

export const sampleWithPartialData: IAgencyInfo = {
  id: 21572,
  name: 'hence outgoing',
  logoUrl: 'quick scarily',
  headerPhotoUrl: 'aw before really',
  whatsappNumber: 'miskey',
  address: 'blushing as quadruple',
  aboutText: '../fake-data/blob/hipster.txt',
};

export const sampleWithFullData: IAgencyInfo = {
  id: 27106,
  name: 'meh readmit',
  logoUrl: 'uh-huh',
  headerPhotoUrl: 'legislature underneath greedily',
  phone: '643-887-5601 x023',
  whatsappNumber: 'gee hype truthfully',
  address: 'outside dead',
  openingHours: '../fake-data/blob/hipster.txt',
  aboutText: '../fake-data/blob/hipster.txt',
  latitude: -8.25,
  longitude: 161.34,
};

export const sampleWithNewData: NewAgencyInfo = {
  name: 'ew fondly',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
