import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IAmenity, NewAmenity } from '../amenity.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAmenity for edit and NewAmenityFormGroupInput for create.
 */
type AmenityFormGroupInput = IAmenity | PartialWithRequiredKeyOf<NewAmenity>;

type AmenityFormDefaults = Pick<NewAmenity, 'id' | 'properties'>;

type AmenityFormGroupContent = {
  id: FormControl<IAmenity['id'] | NewAmenity['id']>;
  label: FormControl<IAmenity['label']>;
  properties: FormControl<IAmenity['properties']>;
};

export type AmenityFormGroup = FormGroup<AmenityFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AmenityFormService {
  createAmenityFormGroup(amenity: AmenityFormGroupInput = { id: null }): AmenityFormGroup {
    const amenityRawValue = {
      ...this.getFormDefaults(),
      ...amenity,
    };
    return new FormGroup<AmenityFormGroupContent>({
      id: new FormControl(
        { value: amenityRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      label: new FormControl(amenityRawValue.label, {
        validators: [Validators.required, Validators.minLength(2), Validators.maxLength(100)],
      }),
      properties: new FormControl(amenityRawValue.properties ?? []),
    });
  }

  getAmenity(form: AmenityFormGroup): IAmenity | NewAmenity {
    return form.getRawValue() as IAmenity | NewAmenity;
  }

  resetForm(form: AmenityFormGroup, amenity: AmenityFormGroupInput): void {
    const amenityRawValue = { ...this.getFormDefaults(), ...amenity };
    form.reset(
      {
        ...amenityRawValue,
        id: { value: amenityRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): AmenityFormDefaults {
    return {
      id: null,
      properties: [],
    };
  }
}
