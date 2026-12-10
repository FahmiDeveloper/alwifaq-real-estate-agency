import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../inquiry.test-samples';

import { InquiryFormService } from './inquiry-form.service';

describe('Inquiry Form Service', () => {
  let service: InquiryFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(InquiryFormService);
  });

  describe('Service methods', () => {
    describe('createInquiryFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createInquiryFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            message: expect.any(Object),
            source: expect.any(Object),
            status: expect.any(Object),
            privateNote: expect.any(Object),
            createdAt: expect.any(Object),
            client: expect.any(Object),
            property: expect.any(Object),
            enteredBy: expect.any(Object),
            processedBy: expect.any(Object),
          }),
        );
      });

      it('passing IInquiry should create a new form with FormGroup', () => {
        const formGroup = service.createInquiryFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            message: expect.any(Object),
            source: expect.any(Object),
            status: expect.any(Object),
            privateNote: expect.any(Object),
            createdAt: expect.any(Object),
            client: expect.any(Object),
            property: expect.any(Object),
            enteredBy: expect.any(Object),
            processedBy: expect.any(Object),
          }),
        );
      });
    });

    describe('getInquiry', () => {
      it('should return NewInquiry for default Inquiry initial value', () => {
        const formGroup = service.createInquiryFormGroup(sampleWithNewData);

        const inquiry = service.getInquiry(formGroup) as any;

        expect(inquiry).toMatchObject(sampleWithNewData);
      });

      it('should return NewInquiry for empty Inquiry initial value', () => {
        const formGroup = service.createInquiryFormGroup();

        const inquiry = service.getInquiry(formGroup) as any;

        expect(inquiry).toMatchObject({});
      });

      it('should return IInquiry', () => {
        const formGroup = service.createInquiryFormGroup(sampleWithRequiredData);

        const inquiry = service.getInquiry(formGroup) as any;

        expect(inquiry).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IInquiry should not enable id FormControl', () => {
        const formGroup = service.createInquiryFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewInquiry should disable id FormControl', () => {
        const formGroup = service.createInquiryFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
