import { ICity } from 'app/entities/city/city.model';

export interface IDistrict {
  id: number;
  name?: string | null;
  city?: Pick<ICity, 'id' | 'name'> | null;
}

export type NewDistrict = Omit<IDistrict, 'id'> & { id: null };
