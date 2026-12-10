import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IAmenity } from '../amenity.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../amenity.test-samples';

import { AmenityService } from './amenity.service';

const requireRestSample: IAmenity = {
  ...sampleWithRequiredData,
};

describe('Amenity Service', () => {
  let service: AmenityService;
  let httpMock: HttpTestingController;
  let expectedResult: IAmenity | IAmenity[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(AmenityService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a Amenity', () => {
      const amenity = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(amenity).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Amenity', () => {
      const amenity = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(amenity).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Amenity', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Amenity', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Amenity', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addAmenityToCollectionIfMissing', () => {
      it('should add a Amenity to an empty array', () => {
        const amenity: IAmenity = sampleWithRequiredData;
        expectedResult = service.addAmenityToCollectionIfMissing([], amenity);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(amenity);
      });

      it('should not add a Amenity to an array that contains it', () => {
        const amenity: IAmenity = sampleWithRequiredData;
        const amenityCollection: IAmenity[] = [
          {
            ...amenity,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addAmenityToCollectionIfMissing(amenityCollection, amenity);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Amenity to an array that doesn't contain it", () => {
        const amenity: IAmenity = sampleWithRequiredData;
        const amenityCollection: IAmenity[] = [sampleWithPartialData];
        expectedResult = service.addAmenityToCollectionIfMissing(amenityCollection, amenity);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(amenity);
      });

      it('should add only unique Amenity to an array', () => {
        const amenityArray: IAmenity[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const amenityCollection: IAmenity[] = [sampleWithRequiredData];
        expectedResult = service.addAmenityToCollectionIfMissing(amenityCollection, ...amenityArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const amenity: IAmenity = sampleWithRequiredData;
        const amenity2: IAmenity = sampleWithPartialData;
        expectedResult = service.addAmenityToCollectionIfMissing([], amenity, amenity2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(amenity);
        expect(expectedResult).toContain(amenity2);
      });

      it('should accept null and undefined values', () => {
        const amenity: IAmenity = sampleWithRequiredData;
        expectedResult = service.addAmenityToCollectionIfMissing([], null, amenity, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(amenity);
      });

      it('should return initial array if no Amenity is added', () => {
        const amenityCollection: IAmenity[] = [sampleWithRequiredData];
        expectedResult = service.addAmenityToCollectionIfMissing(amenityCollection, undefined, null);
        expect(expectedResult).toEqual(amenityCollection);
      });
    });

    describe('compareAmenity', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareAmenity(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 29889 };
        const entity2 = null;

        const compareResult1 = service.compareAmenity(entity1, entity2);
        const compareResult2 = service.compareAmenity(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 29889 };
        const entity2 = { id: 7359 };

        const compareResult1 = service.compareAmenity(entity1, entity2);
        const compareResult2 = service.compareAmenity(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 29889 };
        const entity2 = { id: 29889 };

        const compareResult1 = service.compareAmenity(entity1, entity2);
        const compareResult2 = service.compareAmenity(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
