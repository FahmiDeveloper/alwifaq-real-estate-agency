import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { ICity } from 'app/entities/city/city.model';
import { CityService } from 'app/entities/city/service/city.service';
import { IDistrict } from 'app/entities/district/district.model';
import { DistrictService } from 'app/entities/district/service/district.service';
import { IUser } from 'app/entities/user/user.model';
import { UserService } from 'app/entities/user/service/user.service';
import { IAmenity } from 'app/entities/amenity/amenity.model';
import { AmenityService } from 'app/entities/amenity/service/amenity.service';
import { IProperty } from '../property.model';
import { PropertyService } from '../service/property.service';
import { PropertyFormService } from './property-form.service';

import { PropertyUpdateComponent } from './property-update.component';

describe('Property Management Update Component', () => {
  let comp: PropertyUpdateComponent;
  let fixture: ComponentFixture<PropertyUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let propertyFormService: PropertyFormService;
  let propertyService: PropertyService;
  let cityService: CityService;
  let districtService: DistrictService;
  let userService: UserService;
  let amenityService: AmenityService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [PropertyUpdateComponent],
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
      .overrideTemplate(PropertyUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(PropertyUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    propertyFormService = TestBed.inject(PropertyFormService);
    propertyService = TestBed.inject(PropertyService);
    cityService = TestBed.inject(CityService);
    districtService = TestBed.inject(DistrictService);
    userService = TestBed.inject(UserService);
    amenityService = TestBed.inject(AmenityService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call City query and add missing value', () => {
      const property: IProperty = { id: 19222 };
      const city: ICity = { id: 4824 };
      property.city = city;

      const cityCollection: ICity[] = [{ id: 4824 }];
      jest.spyOn(cityService, 'query').mockReturnValue(of(new HttpResponse({ body: cityCollection })));
      const additionalCities = [city];
      const expectedCollection: ICity[] = [...additionalCities, ...cityCollection];
      jest.spyOn(cityService, 'addCityToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ property });
      comp.ngOnInit();

      expect(cityService.query).toHaveBeenCalled();
      expect(cityService.addCityToCollectionIfMissing).toHaveBeenCalledWith(
        cityCollection,
        ...additionalCities.map(expect.objectContaining),
      );
      expect(comp.citiesSharedCollection).toEqual(expectedCollection);
    });

    it('should call District query and add missing value', () => {
      const property: IProperty = { id: 19222 };
      const district: IDistrict = { id: 3566 };
      property.district = district;

      const districtCollection: IDistrict[] = [{ id: 3566 }];
      jest.spyOn(districtService, 'query').mockReturnValue(of(new HttpResponse({ body: districtCollection })));
      const additionalDistricts = [district];
      const expectedCollection: IDistrict[] = [...additionalDistricts, ...districtCollection];
      jest.spyOn(districtService, 'addDistrictToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ property });
      comp.ngOnInit();

      expect(districtService.query).toHaveBeenCalled();
      expect(districtService.addDistrictToCollectionIfMissing).toHaveBeenCalledWith(
        districtCollection,
        ...additionalDistricts.map(expect.objectContaining),
      );
      expect(comp.districtsSharedCollection).toEqual(expectedCollection);
    });

    it('should call User query and add missing value', () => {
      const property: IProperty = { id: 19222 };
      const createdBy: IUser = { id: 3944 };
      property.createdBy = createdBy;

      const userCollection: IUser[] = [{ id: 3944 }];
      jest.spyOn(userService, 'query').mockReturnValue(of(new HttpResponse({ body: userCollection })));
      const additionalUsers = [createdBy];
      const expectedCollection: IUser[] = [...additionalUsers, ...userCollection];
      jest.spyOn(userService, 'addUserToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ property });
      comp.ngOnInit();

      expect(userService.query).toHaveBeenCalled();
      expect(userService.addUserToCollectionIfMissing).toHaveBeenCalledWith(
        userCollection,
        ...additionalUsers.map(expect.objectContaining),
      );
      expect(comp.usersSharedCollection).toEqual(expectedCollection);
    });

    it('should call Amenity query and add missing value', () => {
      const property: IProperty = { id: 19222 };
      const amenities: IAmenity[] = [{ id: 29889 }];
      property.amenities = amenities;

      const amenityCollection: IAmenity[] = [{ id: 29889 }];
      jest.spyOn(amenityService, 'query').mockReturnValue(of(new HttpResponse({ body: amenityCollection })));
      const additionalAmenities = [...amenities];
      const expectedCollection: IAmenity[] = [...additionalAmenities, ...amenityCollection];
      jest.spyOn(amenityService, 'addAmenityToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ property });
      comp.ngOnInit();

      expect(amenityService.query).toHaveBeenCalled();
      expect(amenityService.addAmenityToCollectionIfMissing).toHaveBeenCalledWith(
        amenityCollection,
        ...additionalAmenities.map(expect.objectContaining),
      );
      expect(comp.amenitiesSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const property: IProperty = { id: 19222 };
      const city: ICity = { id: 4824 };
      property.city = city;
      const district: IDistrict = { id: 3566 };
      property.district = district;
      const createdBy: IUser = { id: 3944 };
      property.createdBy = createdBy;
      const amenity: IAmenity = { id: 29889 };
      property.amenities = [amenity];

      activatedRoute.data = of({ property });
      comp.ngOnInit();

      expect(comp.citiesSharedCollection).toContainEqual(city);
      expect(comp.districtsSharedCollection).toContainEqual(district);
      expect(comp.usersSharedCollection).toContainEqual(createdBy);
      expect(comp.amenitiesSharedCollection).toContainEqual(amenity);
      expect(comp.property).toEqual(property);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IProperty>>();
      const property = { id: 30394 };
      jest.spyOn(propertyFormService, 'getProperty').mockReturnValue(property);
      jest.spyOn(propertyService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ property });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: property }));
      saveSubject.complete();

      // THEN
      expect(propertyFormService.getProperty).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(propertyService.update).toHaveBeenCalledWith(expect.objectContaining(property));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IProperty>>();
      const property = { id: 30394 };
      jest.spyOn(propertyFormService, 'getProperty').mockReturnValue({ id: null });
      jest.spyOn(propertyService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ property: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: property }));
      saveSubject.complete();

      // THEN
      expect(propertyFormService.getProperty).toHaveBeenCalled();
      expect(propertyService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IProperty>>();
      const property = { id: 30394 };
      jest.spyOn(propertyService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ property });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(propertyService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareCity', () => {
      it('should forward to cityService', () => {
        const entity = { id: 4824 };
        const entity2 = { id: 8029 };
        jest.spyOn(cityService, 'compareCity');
        comp.compareCity(entity, entity2);
        expect(cityService.compareCity).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareDistrict', () => {
      it('should forward to districtService', () => {
        const entity = { id: 3566 };
        const entity2 = { id: 19151 };
        jest.spyOn(districtService, 'compareDistrict');
        comp.compareDistrict(entity, entity2);
        expect(districtService.compareDistrict).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareUser', () => {
      it('should forward to userService', () => {
        const entity = { id: 3944 };
        const entity2 = { id: 6275 };
        jest.spyOn(userService, 'compareUser');
        comp.compareUser(entity, entity2);
        expect(userService.compareUser).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareAmenity', () => {
      it('should forward to amenityService', () => {
        const entity = { id: 29889 };
        const entity2 = { id: 7359 };
        jest.spyOn(amenityService, 'compareAmenity');
        comp.compareAmenity(entity, entity2);
        expect(amenityService.compareAmenity).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
