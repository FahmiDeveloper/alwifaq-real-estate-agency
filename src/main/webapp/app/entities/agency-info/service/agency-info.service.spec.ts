import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IAgencyInfo } from '../agency-info.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../agency-info.test-samples';

import { AgencyInfoService } from './agency-info.service';

const requireRestSample: IAgencyInfo = {
  ...sampleWithRequiredData,
};

describe('AgencyInfo Service', () => {
  let service: AgencyInfoService;
  let httpMock: HttpTestingController;
  let expectedResult: IAgencyInfo | IAgencyInfo[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(AgencyInfoService);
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

    it('should create a AgencyInfo', () => {
      const agencyInfo = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(agencyInfo).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a AgencyInfo', () => {
      const agencyInfo = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(agencyInfo).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a AgencyInfo', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of AgencyInfo', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a AgencyInfo', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addAgencyInfoToCollectionIfMissing', () => {
      it('should add a AgencyInfo to an empty array', () => {
        const agencyInfo: IAgencyInfo = sampleWithRequiredData;
        expectedResult = service.addAgencyInfoToCollectionIfMissing([], agencyInfo);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(agencyInfo);
      });

      it('should not add a AgencyInfo to an array that contains it', () => {
        const agencyInfo: IAgencyInfo = sampleWithRequiredData;
        const agencyInfoCollection: IAgencyInfo[] = [
          {
            ...agencyInfo,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addAgencyInfoToCollectionIfMissing(agencyInfoCollection, agencyInfo);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a AgencyInfo to an array that doesn't contain it", () => {
        const agencyInfo: IAgencyInfo = sampleWithRequiredData;
        const agencyInfoCollection: IAgencyInfo[] = [sampleWithPartialData];
        expectedResult = service.addAgencyInfoToCollectionIfMissing(agencyInfoCollection, agencyInfo);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(agencyInfo);
      });

      it('should add only unique AgencyInfo to an array', () => {
        const agencyInfoArray: IAgencyInfo[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const agencyInfoCollection: IAgencyInfo[] = [sampleWithRequiredData];
        expectedResult = service.addAgencyInfoToCollectionIfMissing(agencyInfoCollection, ...agencyInfoArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const agencyInfo: IAgencyInfo = sampleWithRequiredData;
        const agencyInfo2: IAgencyInfo = sampleWithPartialData;
        expectedResult = service.addAgencyInfoToCollectionIfMissing([], agencyInfo, agencyInfo2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(agencyInfo);
        expect(expectedResult).toContain(agencyInfo2);
      });

      it('should accept null and undefined values', () => {
        const agencyInfo: IAgencyInfo = sampleWithRequiredData;
        expectedResult = service.addAgencyInfoToCollectionIfMissing([], null, agencyInfo, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(agencyInfo);
      });

      it('should return initial array if no AgencyInfo is added', () => {
        const agencyInfoCollection: IAgencyInfo[] = [sampleWithRequiredData];
        expectedResult = service.addAgencyInfoToCollectionIfMissing(agencyInfoCollection, undefined, null);
        expect(expectedResult).toEqual(agencyInfoCollection);
      });
    });

    describe('compareAgencyInfo', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareAgencyInfo(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 20439 };
        const entity2 = null;

        const compareResult1 = service.compareAgencyInfo(entity1, entity2);
        const compareResult2 = service.compareAgencyInfo(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 20439 };
        const entity2 = { id: 7647 };

        const compareResult1 = service.compareAgencyInfo(entity1, entity2);
        const compareResult2 = service.compareAgencyInfo(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 20439 };
        const entity2 = { id: 20439 };

        const compareResult1 = service.compareAgencyInfo(entity1, entity2);
        const compareResult2 = service.compareAgencyInfo(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
