import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../agency-info.test-samples';

import { AgencyInfoFormService } from './agency-info-form.service';

describe('AgencyInfo Form Service', () => {
  let service: AgencyInfoFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(AgencyInfoFormService);
  });

  describe('Service methods', () => {
    describe('createAgencyInfoFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAgencyInfoFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            logoUrl: expect.any(Object),
            headerPhotoUrl: expect.any(Object),
            phone: expect.any(Object),
            whatsappNumber: expect.any(Object),
            address: expect.any(Object),
            openingHours: expect.any(Object),
            aboutText: expect.any(Object),
            latitude: expect.any(Object),
            longitude: expect.any(Object),
          }),
        );
      });

      it('passing IAgencyInfo should create a new form with FormGroup', () => {
        const formGroup = service.createAgencyInfoFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            logoUrl: expect.any(Object),
            headerPhotoUrl: expect.any(Object),
            phone: expect.any(Object),
            whatsappNumber: expect.any(Object),
            address: expect.any(Object),
            openingHours: expect.any(Object),
            aboutText: expect.any(Object),
            latitude: expect.any(Object),
            longitude: expect.any(Object),
          }),
        );
      });
    });

    describe('getAgencyInfo', () => {
      it('should return NewAgencyInfo for default AgencyInfo initial value', () => {
        const formGroup = service.createAgencyInfoFormGroup(sampleWithNewData);

        const agencyInfo = service.getAgencyInfo(formGroup) as any;

        expect(agencyInfo).toMatchObject(sampleWithNewData);
      });

      it('should return NewAgencyInfo for empty AgencyInfo initial value', () => {
        const formGroup = service.createAgencyInfoFormGroup();

        const agencyInfo = service.getAgencyInfo(formGroup) as any;

        expect(agencyInfo).toMatchObject({});
      });

      it('should return IAgencyInfo', () => {
        const formGroup = service.createAgencyInfoFormGroup(sampleWithRequiredData);

        const agencyInfo = service.getAgencyInfo(formGroup) as any;

        expect(agencyInfo).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAgencyInfo should not enable id FormControl', () => {
        const formGroup = service.createAgencyInfoFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAgencyInfo should disable id FormControl', () => {
        const formGroup = service.createAgencyInfoFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
