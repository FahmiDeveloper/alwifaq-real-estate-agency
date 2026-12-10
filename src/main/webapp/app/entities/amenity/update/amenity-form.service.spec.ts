import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../amenity.test-samples';

import { AmenityFormService } from './amenity-form.service';

describe('Amenity Form Service', () => {
  let service: AmenityFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(AmenityFormService);
  });

  describe('Service methods', () => {
    describe('createAmenityFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAmenityFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            label: expect.any(Object),
            properties: expect.any(Object),
          }),
        );
      });

      it('passing IAmenity should create a new form with FormGroup', () => {
        const formGroup = service.createAmenityFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            label: expect.any(Object),
            properties: expect.any(Object),
          }),
        );
      });
    });

    describe('getAmenity', () => {
      it('should return NewAmenity for default Amenity initial value', () => {
        const formGroup = service.createAmenityFormGroup(sampleWithNewData);

        const amenity = service.getAmenity(formGroup) as any;

        expect(amenity).toMatchObject(sampleWithNewData);
      });

      it('should return NewAmenity for empty Amenity initial value', () => {
        const formGroup = service.createAmenityFormGroup();

        const amenity = service.getAmenity(formGroup) as any;

        expect(amenity).toMatchObject({});
      });

      it('should return IAmenity', () => {
        const formGroup = service.createAmenityFormGroup(sampleWithRequiredData);

        const amenity = service.getAmenity(formGroup) as any;

        expect(amenity).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAmenity should not enable id FormControl', () => {
        const formGroup = service.createAmenityFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAmenity should disable id FormControl', () => {
        const formGroup = service.createAmenityFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
