import { IProperty } from 'app/entities/property/property.model';

export interface IAmenity {
  id: number;
  label?: string | null;
  properties?: Pick<IProperty, 'id'>[] | null;
}

export type NewAmenity = Omit<IAmenity, 'id'> & { id: null };
