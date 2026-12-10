import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IInquiry, NewInquiry } from '../inquiry.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IInquiry for edit and NewInquiryFormGroupInput for create.
 */
type InquiryFormGroupInput = IInquiry | PartialWithRequiredKeyOf<NewInquiry>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IInquiry | NewInquiry> = Omit<T, 'createdAt'> & {
  createdAt?: string | null;
};

type InquiryFormRawValue = FormValueOf<IInquiry>;

type NewInquiryFormRawValue = FormValueOf<NewInquiry>;

type InquiryFormDefaults = Pick<NewInquiry, 'id' | 'createdAt'>;

type InquiryFormGroupContent = {
  id: FormControl<InquiryFormRawValue['id'] | NewInquiry['id']>;
  message: FormControl<InquiryFormRawValue['message']>;
  source: FormControl<InquiryFormRawValue['source']>;
  status: FormControl<InquiryFormRawValue['status']>;
  privateNote: FormControl<InquiryFormRawValue['privateNote']>;
  createdAt: FormControl<InquiryFormRawValue['createdAt']>;
  client: FormControl<InquiryFormRawValue['client']>;
  property: FormControl<InquiryFormRawValue['property']>;
  enteredBy: FormControl<InquiryFormRawValue['enteredBy']>;
  processedBy: FormControl<InquiryFormRawValue['processedBy']>;
};

export type InquiryFormGroup = FormGroup<InquiryFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class InquiryFormService {
  createInquiryFormGroup(inquiry: InquiryFormGroupInput = { id: null }): InquiryFormGroup {
    const inquiryRawValue = this.convertInquiryToInquiryRawValue({
      ...this.getFormDefaults(),
      ...inquiry,
    });
    return new FormGroup<InquiryFormGroupContent>({
      id: new FormControl(
        { value: inquiryRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      message: new FormControl(inquiryRawValue.message),
      source: new FormControl(inquiryRawValue.source, {
        validators: [Validators.required],
      }),
      status: new FormControl(inquiryRawValue.status, {
        validators: [Validators.required],
      }),
      privateNote: new FormControl(inquiryRawValue.privateNote),
      createdAt: new FormControl(inquiryRawValue.createdAt, {
        validators: [Validators.required],
      }),
      client: new FormControl(inquiryRawValue.client, {
        validators: [Validators.required],
      }),
      property: new FormControl(inquiryRawValue.property),
      enteredBy: new FormControl(inquiryRawValue.enteredBy),
      processedBy: new FormControl(inquiryRawValue.processedBy),
    });
  }

  getInquiry(form: InquiryFormGroup): IInquiry | NewInquiry {
    return this.convertInquiryRawValueToInquiry(form.getRawValue() as InquiryFormRawValue | NewInquiryFormRawValue);
  }

  resetForm(form: InquiryFormGroup, inquiry: InquiryFormGroupInput): void {
    const inquiryRawValue = this.convertInquiryToInquiryRawValue({ ...this.getFormDefaults(), ...inquiry });
    form.reset(
      {
        ...inquiryRawValue,
        id: { value: inquiryRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): InquiryFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      createdAt: currentTime,
    };
  }

  private convertInquiryRawValueToInquiry(rawInquiry: InquiryFormRawValue | NewInquiryFormRawValue): IInquiry | NewInquiry {
    return {
      ...rawInquiry,
      createdAt: dayjs(rawInquiry.createdAt, DATE_TIME_FORMAT),
    };
  }

  private convertInquiryToInquiryRawValue(
    inquiry: IInquiry | (Partial<NewInquiry> & InquiryFormDefaults),
  ): InquiryFormRawValue | PartialWithRequiredKeyOf<NewInquiryFormRawValue> {
    return {
      ...inquiry,
      createdAt: inquiry.createdAt ? inquiry.createdAt.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
