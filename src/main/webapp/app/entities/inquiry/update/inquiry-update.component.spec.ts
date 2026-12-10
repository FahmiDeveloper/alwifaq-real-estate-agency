import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IClient } from 'app/entities/client/client.model';
import { ClientService } from 'app/entities/client/service/client.service';
import { IProperty } from 'app/entities/property/property.model';
import { PropertyService } from 'app/entities/property/service/property.service';
import { IUser } from 'app/entities/user/user.model';
import { UserService } from 'app/entities/user/service/user.service';
import { IInquiry } from '../inquiry.model';
import { InquiryService } from '../service/inquiry.service';
import { InquiryFormService } from './inquiry-form.service';

import { InquiryUpdateComponent } from './inquiry-update.component';

describe('Inquiry Management Update Component', () => {
  let comp: InquiryUpdateComponent;
  let fixture: ComponentFixture<InquiryUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let inquiryFormService: InquiryFormService;
  let inquiryService: InquiryService;
  let clientService: ClientService;
  let propertyService: PropertyService;
  let userService: UserService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [InquiryUpdateComponent],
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
      .overrideTemplate(InquiryUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(InquiryUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    inquiryFormService = TestBed.inject(InquiryFormService);
    inquiryService = TestBed.inject(InquiryService);
    clientService = TestBed.inject(ClientService);
    propertyService = TestBed.inject(PropertyService);
    userService = TestBed.inject(UserService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Client query and add missing value', () => {
      const inquiry: IInquiry = { id: 27250 };
      const client: IClient = { id: 26282 };
      inquiry.client = client;

      const clientCollection: IClient[] = [{ id: 26282 }];
      jest.spyOn(clientService, 'query').mockReturnValue(of(new HttpResponse({ body: clientCollection })));
      const additionalClients = [client];
      const expectedCollection: IClient[] = [...additionalClients, ...clientCollection];
      jest.spyOn(clientService, 'addClientToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ inquiry });
      comp.ngOnInit();

      expect(clientService.query).toHaveBeenCalled();
      expect(clientService.addClientToCollectionIfMissing).toHaveBeenCalledWith(
        clientCollection,
        ...additionalClients.map(expect.objectContaining),
      );
      expect(comp.clientsSharedCollection).toEqual(expectedCollection);
    });

    it('should call Property query and add missing value', () => {
      const inquiry: IInquiry = { id: 27250 };
      const property: IProperty = { id: 30394 };
      inquiry.property = property;

      const propertyCollection: IProperty[] = [{ id: 30394 }];
      jest.spyOn(propertyService, 'query').mockReturnValue(of(new HttpResponse({ body: propertyCollection })));
      const additionalProperties = [property];
      const expectedCollection: IProperty[] = [...additionalProperties, ...propertyCollection];
      jest.spyOn(propertyService, 'addPropertyToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ inquiry });
      comp.ngOnInit();

      expect(propertyService.query).toHaveBeenCalled();
      expect(propertyService.addPropertyToCollectionIfMissing).toHaveBeenCalledWith(
        propertyCollection,
        ...additionalProperties.map(expect.objectContaining),
      );
      expect(comp.propertiesSharedCollection).toEqual(expectedCollection);
    });

    it('should call User query and add missing value', () => {
      const inquiry: IInquiry = { id: 27250 };
      const enteredBy: IUser = { id: 3944 };
      inquiry.enteredBy = enteredBy;
      const processedBy: IUser = { id: 3944 };
      inquiry.processedBy = processedBy;

      const userCollection: IUser[] = [{ id: 3944 }];
      jest.spyOn(userService, 'query').mockReturnValue(of(new HttpResponse({ body: userCollection })));
      const additionalUsers = [enteredBy, processedBy];
      const expectedCollection: IUser[] = [...additionalUsers, ...userCollection];
      jest.spyOn(userService, 'addUserToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ inquiry });
      comp.ngOnInit();

      expect(userService.query).toHaveBeenCalled();
      expect(userService.addUserToCollectionIfMissing).toHaveBeenCalledWith(
        userCollection,
        ...additionalUsers.map(expect.objectContaining),
      );
      expect(comp.usersSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const inquiry: IInquiry = { id: 27250 };
      const client: IClient = { id: 26282 };
      inquiry.client = client;
      const property: IProperty = { id: 30394 };
      inquiry.property = property;
      const enteredBy: IUser = { id: 3944 };
      inquiry.enteredBy = enteredBy;
      const processedBy: IUser = { id: 3944 };
      inquiry.processedBy = processedBy;

      activatedRoute.data = of({ inquiry });
      comp.ngOnInit();

      expect(comp.clientsSharedCollection).toContainEqual(client);
      expect(comp.propertiesSharedCollection).toContainEqual(property);
      expect(comp.usersSharedCollection).toContainEqual(enteredBy);
      expect(comp.usersSharedCollection).toContainEqual(processedBy);
      expect(comp.inquiry).toEqual(inquiry);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInquiry>>();
      const inquiry = { id: 9728 };
      jest.spyOn(inquiryFormService, 'getInquiry').mockReturnValue(inquiry);
      jest.spyOn(inquiryService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ inquiry });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: inquiry }));
      saveSubject.complete();

      // THEN
      expect(inquiryFormService.getInquiry).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(inquiryService.update).toHaveBeenCalledWith(expect.objectContaining(inquiry));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInquiry>>();
      const inquiry = { id: 9728 };
      jest.spyOn(inquiryFormService, 'getInquiry').mockReturnValue({ id: null });
      jest.spyOn(inquiryService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ inquiry: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: inquiry }));
      saveSubject.complete();

      // THEN
      expect(inquiryFormService.getInquiry).toHaveBeenCalled();
      expect(inquiryService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInquiry>>();
      const inquiry = { id: 9728 };
      jest.spyOn(inquiryService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ inquiry });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(inquiryService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareClient', () => {
      it('should forward to clientService', () => {
        const entity = { id: 26282 };
        const entity2 = { id: 16836 };
        jest.spyOn(clientService, 'compareClient');
        comp.compareClient(entity, entity2);
        expect(clientService.compareClient).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareProperty', () => {
      it('should forward to propertyService', () => {
        const entity = { id: 30394 };
        const entity2 = { id: 19222 };
        jest.spyOn(propertyService, 'compareProperty');
        comp.compareProperty(entity, entity2);
        expect(propertyService.compareProperty).toHaveBeenCalledWith(entity, entity2);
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
  });
});
