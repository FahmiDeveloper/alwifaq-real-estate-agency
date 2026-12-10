import { IProperty } from 'app/entities/property/property.model';
import { MediaType } from 'app/entities/enumerations/media-type.model';

export interface IMedia {
  id: number;
  type?: keyof typeof MediaType | null;
  url?: string | null;
  thumbnailUrl?: string | null;
  displayOrder?: number | null;
  isPrimary?: boolean | null;
  durationSeconds?: number | null;
  sizeBytes?: number | null;
  property?: Pick<IProperty, 'id' | 'reference'> | null;
}

export type NewMedia = Omit<IMedia, 'id'> & { id: null };
