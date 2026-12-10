import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IInquiry } from '../inquiry.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../inquiry.test-samples';

import { InquiryService, RestInquiry } from './inquiry.service';

const requireRestSample: RestInquiry = {
  ...sampleWithRequiredData,
  createdAt: sampleWithRequiredData.createdAt?.toJSON(),
};

describe('Inquiry Service', () => {
  let service: InquiryService;
  let httpMock: HttpTestingController;
  let expectedResult: IInquiry | IInquiry[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(InquiryService);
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

    it('should create a Inquiry', () => {
      const inquiry = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(inquiry).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Inquiry', () => {
      const inquiry = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(inquiry).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Inquiry', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Inquiry', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Inquiry', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addInquiryToCollectionIfMissing', () => {
      it('should add a Inquiry to an empty array', () => {
        const inquiry: IInquiry = sampleWithRequiredData;
        expectedResult = service.addInquiryToCollectionIfMissing([], inquiry);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(inquiry);
      });

      it('should not add a Inquiry to an array that contains it', () => {
        const inquiry: IInquiry = sampleWithRequiredData;
        const inquiryCollection: IInquiry[] = [
          {
            ...inquiry,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addInquiryToCollectionIfMissing(inquiryCollection, inquiry);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Inquiry to an array that doesn't contain it", () => {
        const inquiry: IInquiry = sampleWithRequiredData;
        const inquiryCollection: IInquiry[] = [sampleWithPartialData];
        expectedResult = service.addInquiryToCollectionIfMissing(inquiryCollection, inquiry);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(inquiry);
      });

      it('should add only unique Inquiry to an array', () => {
        const inquiryArray: IInquiry[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const inquiryCollection: IInquiry[] = [sampleWithRequiredData];
        expectedResult = service.addInquiryToCollectionIfMissing(inquiryCollection, ...inquiryArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const inquiry: IInquiry = sampleWithRequiredData;
        const inquiry2: IInquiry = sampleWithPartialData;
        expectedResult = service.addInquiryToCollectionIfMissing([], inquiry, inquiry2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(inquiry);
        expect(expectedResult).toContain(inquiry2);
      });

      it('should accept null and undefined values', () => {
        const inquiry: IInquiry = sampleWithRequiredData;
        expectedResult = service.addInquiryToCollectionIfMissing([], null, inquiry, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(inquiry);
      });

      it('should return initial array if no Inquiry is added', () => {
        const inquiryCollection: IInquiry[] = [sampleWithRequiredData];
        expectedResult = service.addInquiryToCollectionIfMissing(inquiryCollection, undefined, null);
        expect(expectedResult).toEqual(inquiryCollection);
      });
    });

    describe('compareInquiry', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareInquiry(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 9728 };
        const entity2 = null;

        const compareResult1 = service.compareInquiry(entity1, entity2);
        const compareResult2 = service.compareInquiry(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 9728 };
        const entity2 = { id: 27250 };

        const compareResult1 = service.compareInquiry(entity1, entity2);
        const compareResult2 = service.compareInquiry(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 9728 };
        const entity2 = { id: 9728 };

        const compareResult1 = service.compareInquiry(entity1, entity2);
        const compareResult2 = service.compareInquiry(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
