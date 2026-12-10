import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IProperty, NewProperty } from '../property.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IProperty for edit and NewPropertyFormGroupInput for create.
 */
type PropertyFormGroupInput = IProperty | PartialWithRequiredKeyOf<NewProperty>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IProperty | NewProperty> = Omit<T, 'createdAt' | 'publishedAt' | 'updatedAt'> & {
  createdAt?: string | null;
  publishedAt?: string | null;
  updatedAt?: string | null;
};

type PropertyFormRawValue = FormValueOf<IProperty>;

type NewPropertyFormRawValue = FormValueOf<NewProperty>;

type PropertyFormDefaults = Pick<NewProperty, 'id' | 'featured' | 'createdAt' | 'publishedAt' | 'updatedAt' | 'amenities'>;

type PropertyFormGroupContent = {
  id: FormControl<PropertyFormRawValue['id'] | NewProperty['id']>;
  reference: FormControl<PropertyFormRawValue['reference']>;
  title: FormControl<PropertyFormRawValue['title']>;
  description: FormControl<PropertyFormRawValue['description']>;
  offerType: FormControl<PropertyFormRawValue['offerType']>;
  propertyType: FormControl<PropertyFormRawValue['propertyType']>;
  price: FormControl<PropertyFormRawValue['price']>;
  area: FormControl<PropertyFormRawValue['area']>;
  bedroomCount: FormControl<PropertyFormRawValue['bedroomCount']>;
  address: FormControl<PropertyFormRawValue['address']>;
  latitude: FormControl<PropertyFormRawValue['latitude']>;
  longitude: FormControl<PropertyFormRawValue['longitude']>;
  publicationStatus: FormControl<PropertyFormRawValue['publicationStatus']>;
  availabilityStatus: FormControl<PropertyFormRawValue['availabilityStatus']>;
  featured: FormControl<PropertyFormRawValue['featured']>;
  viewCount: FormControl<PropertyFormRawValue['viewCount']>;
  createdAt: FormControl<PropertyFormRawValue['createdAt']>;
  publishedAt: FormControl<PropertyFormRawValue['publishedAt']>;
  updatedAt: FormControl<PropertyFormRawValue['updatedAt']>;
  city: FormControl<PropertyFormRawValue['city']>;
  district: FormControl<PropertyFormRawValue['district']>;
  createdBy: FormControl<PropertyFormRawValue['createdBy']>;
  amenities: FormControl<PropertyFormRawValue['amenities']>;
};

export type PropertyFormGroup = FormGroup<PropertyFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class PropertyFormService {
  createPropertyFormGroup(property: PropertyFormGroupInput = { id: null }): PropertyFormGroup {
    const propertyRawValue = this.convertPropertyToPropertyRawValue({
      ...this.getFormDefaults(),
      ...property,
    });
    return new FormGroup<PropertyFormGroupContent>({
      id: new FormControl(
        { value: propertyRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      reference: new FormControl(propertyRawValue.reference, {
        validators: [Validators.maxLength(20)],
      }),
      title: new FormControl(propertyRawValue.title, {
        validators: [Validators.required, Validators.minLength(2), Validators.maxLength(200)],
      }),
      description: new FormControl(propertyRawValue.description),
      offerType: new FormControl(propertyRawValue.offerType, {
        validators: [Validators.required],
      }),
      propertyType: new FormControl(propertyRawValue.propertyType, {
        validators: [Validators.required],
      }),
      price: new FormControl(propertyRawValue.price, {
        validators: [Validators.required, Validators.min(0)],
      }),
      area: new FormControl(propertyRawValue.area, {
        validators: [Validators.min(0)],
      }),
      bedroomCount: new FormControl(propertyRawValue.bedroomCount, {
        validators: [Validators.min(0)],
      }),
      address: new FormControl(propertyRawValue.address, {
        validators: [Validators.maxLength(255)],
      }),
      latitude: new FormControl(propertyRawValue.latitude, {
        validators: [Validators.min(-90), Validators.max(90)],
      }),
      longitude: new FormControl(propertyRawValue.longitude, {
        validators: [Validators.min(-180), Validators.max(180)],
      }),
      publicationStatus: new FormControl(propertyRawValue.publicationStatus, {
        validators: [Validators.required],
      }),
      availabilityStatus: new FormControl(propertyRawValue.availabilityStatus, {
        validators: [Validators.required],
      }),
      featured: new FormControl(propertyRawValue.featured, {
        validators: [Validators.required],
      }),
      viewCount: new FormControl(propertyRawValue.viewCount, {
        validators: [Validators.required, Validators.min(0)],
      }),
      createdAt: new FormControl(propertyRawValue.createdAt, {
        validators: [Validators.required],
      }),
      publishedAt: new FormControl(propertyRawValue.publishedAt),
      updatedAt: new FormControl(propertyRawValue.updatedAt),
      city: new FormControl(propertyRawValue.city, {
        validators: [Validators.required],
      }),
      district: new FormControl(propertyRawValue.district),
      createdBy: new FormControl(propertyRawValue.createdBy),
      amenities: new FormControl(propertyRawValue.amenities ?? []),
    });
  }

  getProperty(form: PropertyFormGroup): IProperty | NewProperty {
    return this.convertPropertyRawValueToProperty(form.getRawValue() as PropertyFormRawValue | NewPropertyFormRawValue);
  }

  resetForm(form: PropertyFormGroup, property: PropertyFormGroupInput): void {
    const propertyRawValue = this.convertPropertyToPropertyRawValue({ ...this.getFormDefaults(), ...property });
    form.reset(
      {
        ...propertyRawValue,
        id: { value: propertyRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): PropertyFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      featured: false,
      createdAt: currentTime,
      publishedAt: currentTime,
      updatedAt: currentTime,
      amenities: [],
    };
  }

  private convertPropertyRawValueToProperty(rawProperty: PropertyFormRawValue | NewPropertyFormRawValue): IProperty | NewProperty {
    return {
      ...rawProperty,
      createdAt: dayjs(rawProperty.createdAt, DATE_TIME_FORMAT),
      publishedAt: dayjs(rawProperty.publishedAt, DATE_TIME_FORMAT),
      updatedAt: dayjs(rawProperty.updatedAt, DATE_TIME_FORMAT),
    };
  }

  private convertPropertyToPropertyRawValue(
    property: IProperty | (Partial<NewProperty> & PropertyFormDefaults),
  ): PropertyFormRawValue | PartialWithRequiredKeyOf<NewPropertyFormRawValue> {
    return {
      ...property,
      createdAt: property.createdAt ? property.createdAt.format(DATE_TIME_FORMAT) : undefined,
      publishedAt: property.publishedAt ? property.publishedAt.format(DATE_TIME_FORMAT) : undefined,
      updatedAt: property.updatedAt ? property.updatedAt.format(DATE_TIME_FORMAT) : undefined,
      amenities: property.amenities ?? [],
    };
  }
}
