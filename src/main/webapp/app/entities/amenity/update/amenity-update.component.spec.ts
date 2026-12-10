import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IProperty } from 'app/entities/property/property.model';
import { PropertyService } from 'app/entities/property/service/property.service';
import { AmenityService } from '../service/amenity.service';
import { IAmenity } from '../amenity.model';
import { AmenityFormService } from './amenity-form.service';

import { AmenityUpdateComponent } from './amenity-update.component';

describe('Amenity Management Update Component', () => {
  let comp: AmenityUpdateComponent;
  let fixture: ComponentFixture<AmenityUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let amenityFormService: AmenityFormService;
  let amenityService: AmenityService;
  let propertyService: PropertyService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [AmenityUpdateComponent],
      providers: [
        provideHttpClient(),
        FormBuilder,
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    })
      .overrideTemplate(AmenityUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(AmenityUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    amenityFormService = TestBed.inject(AmenityFormService);
    amenityService = TestBed.inject(AmenityService);
    propertyService = TestBed.inject(PropertyService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Property query and add missing value', () => {
      const amenity: IAmenity = { id: 7359 };
      const properties: IProperty[] = [{ id: 30394 }];
      amenity.properties = properties;

      const propertyCollection: IProperty[] = [{ id: 30394 }];
      jest.spyOn(propertyService, 'query').mockReturnValue(of(new HttpResponse({ body: propertyCollection })));
      const additionalProperties = [...properties];
      const expectedCollection: IProperty[] = [...additionalProperties, ...propertyCollection];
      jest.spyOn(propertyService, 'addPropertyToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ amenity });
      comp.ngOnInit();

      expect(propertyService.query).toHaveBeenCalled();
      expect(propertyService.addPropertyToCollectionIfMissing).toHaveBeenCalledWith(
        propertyCollection,
        ...additionalProperties.map(expect.objectContaining),
      );
      expect(comp.propertiesSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const amenity: IAmenity = { id: 7359 };
      const property: IProperty = { id: 30394 };
      amenity.properties = [property];

      activatedRoute.data = of({ amenity });
      comp.ngOnInit();

      expect(comp.propertiesSharedCollection).toContainEqual(property);
      expect(comp.amenity).toEqual(amenity);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAmenity>>();
      const amenity = { id: 29889 };
      jest.spyOn(amenityFormService, 'getAmenity').mockReturnValue(amenity);
      jest.spyOn(amenityService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ amenity });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: amenity }));
      saveSubject.complete();

      // THEN
      expect(amenityFormService.getAmenity).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(amenityService.update).toHaveBeenCalledWith(expect.objectContaining(amenity));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAmenity>>();
      const amenity = { id: 29889 };
      jest.spyOn(amenityFormService, 'getAmenity').mockReturnValue({ id: null });
      jest.spyOn(amenityService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ amenity: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: amenity }));
      saveSubject.complete();

      // THEN
      expect(amenityFormService.getAmenity).toHaveBeenCalled();
      expect(amenityService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAmenity>>();
      const amenity = { id: 29889 };
      jest.spyOn(amenityService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ amenity });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(amenityService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareProperty', () => {
      it('should forward to propertyService', () => {
        const entity = { id: 30394 };
        const entity2 = { id: 19222 };
        jest.spyOn(propertyService, 'compareProperty');
        comp.compareProperty(entity, entity2);
        expect(propertyService.compareProperty).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
