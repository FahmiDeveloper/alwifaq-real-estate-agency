import dayjs from 'dayjs/esm';
import { ICity } from 'app/entities/city/city.model';
import { IDistrict } from 'app/entities/district/district.model';
import { IUser } from 'app/entities/user/user.model';
import { IAmenity } from 'app/entities/amenity/amenity.model';
import { OfferType } from 'app/entities/enumerations/offer-type.model';
import { PropertyType } from 'app/entities/enumerations/property-type.model';
import { PublicationStatus } from 'app/entities/enumerations/publication-status.model';
import { AvailabilityStatus } from 'app/entities/enumerations/availability-status.model';

export interface IProperty {
  id: number;
  reference?: string | null;
  title?: string | null;
  description?: string | null;
  offerType?: keyof typeof OfferType | null;
  propertyType?: keyof typeof PropertyType | null;
  price?: number | null;
  area?: number | null;
  bedroomCount?: number | null;
  address?: string | null;
  latitude?: number | null;
  longitude?: number | null;
  publicationStatus?: keyof typeof PublicationStatus | null;
  availabilityStatus?: keyof typeof AvailabilityStatus | null;
  featured?: boolean | null;
  viewCount?: number | null;
  createdAt?: dayjs.Dayjs | null;
  publishedAt?: dayjs.Dayjs | null;
  updatedAt?: dayjs.Dayjs | null;
  city?: Pick<ICity, 'id' | 'name'> | null;
  district?: Pick<IDistrict, 'id' | 'name'> | null;
  createdBy?: Pick<IUser, 'id' | 'login'> | null;
  amenities?: Pick<IAmenity, 'id' | 'label'>[] | null;
}

export type NewProperty = Omit<IProperty, 'id'> & { id: null };
