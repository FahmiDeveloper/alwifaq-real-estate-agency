import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IAgencyInfo, NewAgencyInfo } from '../agency-info.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAgencyInfo for edit and NewAgencyInfoFormGroupInput for create.
 */
type AgencyInfoFormGroupInput = IAgencyInfo | PartialWithRequiredKeyOf<NewAgencyInfo>;

type AgencyInfoFormDefaults = Pick<NewAgencyInfo, 'id'>;

type AgencyInfoFormGroupContent = {
  id: FormControl<IAgencyInfo['id'] | NewAgencyInfo['id']>;
  name: FormControl<IAgencyInfo['name']>;
  logoUrl: FormControl<IAgencyInfo['logoUrl']>;
  headerPhotoUrl: FormControl<IAgencyInfo['headerPhotoUrl']>;
  phone: FormControl<IAgencyInfo['phone']>;
  whatsappNumber: FormControl<IAgencyInfo['whatsappNumber']>;
  address: FormControl<IAgencyInfo['address']>;
  openingHours: FormControl<IAgencyInfo['openingHours']>;
  aboutText: FormControl<IAgencyInfo['aboutText']>;
  latitude: FormControl<IAgencyInfo['latitude']>;
  longitude: FormControl<IAgencyInfo['longitude']>;
};

export type AgencyInfoFormGroup = FormGroup<AgencyInfoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AgencyInfoFormService {
  createAgencyInfoFormGroup(agencyInfo: AgencyInfoFormGroupInput = { id: null }): AgencyInfoFormGroup {
    const agencyInfoRawValue = {
      ...this.getFormDefaults(),
      ...agencyInfo,
    };
    return new FormGroup<AgencyInfoFormGroupContent>({
      id: new FormControl(
        { value: agencyInfoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      name: new FormControl(agencyInfoRawValue.name, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      logoUrl: new FormControl(agencyInfoRawValue.logoUrl, {
        validators: [Validators.maxLength(300)],
      }),
      headerPhotoUrl: new FormControl(agencyInfoRawValue.headerPhotoUrl, {
        validators: [Validators.maxLength(300)],
      }),
      phone: new FormControl(agencyInfoRawValue.phone, {
        validators: [Validators.maxLength(20)],
      }),
      whatsappNumber: new FormControl(agencyInfoRawValue.whatsappNumber, {
        validators: [Validators.maxLength(20)],
      }),
      address: new FormControl(agencyInfoRawValue.address, {
        validators: [Validators.maxLength(255)],
      }),
      openingHours: new FormControl(agencyInfoRawValue.openingHours),
      aboutText: new FormControl(agencyInfoRawValue.aboutText),
      latitude: new FormControl(agencyInfoRawValue.latitude, {
        validators: [Validators.min(-90), Validators.max(90)],
      }),
      longitude: new FormControl(agencyInfoRawValue.longitude, {
        validators: [Validators.min(-180), Validators.max(180)],
      }),
    });
  }

  getAgencyInfo(form: AgencyInfoFormGroup): IAgencyInfo | NewAgencyInfo {
    return form.getRawValue() as IAgencyInfo | NewAgencyInfo;
  }

  resetForm(form: AgencyInfoFormGroup, agencyInfo: AgencyInfoFormGroupInput): void {
    const agencyInfoRawValue = { ...this.getFormDefaults(), ...agencyInfo };
    form.reset(
      {
        ...agencyInfoRawValue,
        id: { value: agencyInfoRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): AgencyInfoFormDefaults {
    return {
      id: null,
    };
  }
}
