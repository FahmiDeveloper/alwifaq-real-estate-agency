import dayjs from 'dayjs/esm';

import { IClient, NewClient } from './client.model';

export const sampleWithRequiredData: IClient = {
  id: 16289,
  name: 'save colour yippee',
  phone: '+2862354189',
  createdAt: dayjs('2026-12-10T07:36'),
};

export const sampleWithPartialData: IClient = {
  id: 13585,
  name: 'while of',
  phone: '+48303429',
  email: 'Elyssa68@yahoo.com',
  createdAt: dayjs('2026-12-10T02:48'),
};

export const sampleWithFullData: IClient = {
  id: 31496,
  name: 'boohoo shipper soggy',
  phone: '+393156726928105',
  email: 'Gladyce.Watsica@hotmail.com',
  createdAt: dayjs('2026-12-10T05:33'),
};

export const sampleWithNewData: NewClient = {
  name: 'seemingly excepting',
  phone: '7575842736',
  createdAt: dayjs('2026-12-10T04:10'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
