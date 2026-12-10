import dayjs from 'dayjs/esm';

import { IInquiry, NewInquiry } from './inquiry.model';

export const sampleWithRequiredData: IInquiry = {
  id: 3920,
  source: 'WEBSITE',
  status: 'IN_PROGRESS',
  createdAt: dayjs('2026-12-10T01:31'),
};

export const sampleWithPartialData: IInquiry = {
  id: 24813,
  source: 'WHATSAPP',
  status: 'IN_PROGRESS',
  createdAt: dayjs('2026-12-10T11:49'),
};

export const sampleWithFullData: IInquiry = {
  id: 5248,
  message: '../fake-data/blob/hipster.txt',
  source: 'PHONE',
  status: 'PROCESSED',
  privateNote: '../fake-data/blob/hipster.txt',
  createdAt: dayjs('2026-12-10T01:31'),
};

export const sampleWithNewData: NewInquiry = {
  source: 'AGENCY',
  status: 'IN_PROGRESS',
  createdAt: dayjs('2026-12-10T12:16'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
