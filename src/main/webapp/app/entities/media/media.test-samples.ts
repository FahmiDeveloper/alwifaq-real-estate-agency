import { IMedia, NewMedia } from './media.model';

export const sampleWithRequiredData: IMedia = {
  id: 18219,
  type: 'VIDEO',
  url: 'https://legal-diver.net',
  thumbnailUrl: 'than rotating',
  displayOrder: 27479,
  isPrimary: false,
};

export const sampleWithPartialData: IMedia = {
  id: 9504,
  type: 'PHOTO',
  url: 'https://international-reorganisation.net',
  thumbnailUrl: 'linear hyena oof',
  displayOrder: 21357,
  isPrimary: true,
  durationSeconds: 29266,
};

export const sampleWithFullData: IMedia = {
  id: 26400,
  type: 'PHOTO',
  url: 'https://extra-large-kiss.com/',
  thumbnailUrl: 'that',
  displayOrder: 9557,
  isPrimary: false,
  durationSeconds: 21030,
  sizeBytes: 24108,
};

export const sampleWithNewData: NewMedia = {
  type: 'VIDEO',
  url: 'https://innocent-creator.biz/',
  thumbnailUrl: 'compete',
  displayOrder: 3464,
  isPrimary: true,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
