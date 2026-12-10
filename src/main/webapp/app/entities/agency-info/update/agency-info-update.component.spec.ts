import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { AgencyInfoService } from '../service/agency-info.service';
import { IAgencyInfo } from '../agency-info.model';
import { AgencyInfoFormService } from './agency-info-form.service';

import { AgencyInfoUpdateComponent } from './agency-info-update.component';

describe('AgencyInfo Management Update Component', () => {
  let comp: AgencyInfoUpdateComponent;
  let fixture: ComponentFixture<AgencyInfoUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let agencyInfoFormService: AgencyInfoFormService;
  let agencyInfoService: AgencyInfoService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [AgencyInfoUpdateComponent],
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
      .overrideTemplate(AgencyInfoUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(AgencyInfoUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    agencyInfoFormService = TestBed.inject(AgencyInfoFormService);
    agencyInfoService = TestBed.inject(AgencyInfoService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const agencyInfo: IAgencyInfo = { id: 7647 };

      activatedRoute.data = of({ agencyInfo });
      comp.ngOnInit();

      expect(comp.agencyInfo).toEqual(agencyInfo);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAgencyInfo>>();
      const agencyInfo = { id: 20439 };
      jest.spyOn(agencyInfoFormService, 'getAgencyInfo').mockReturnValue(agencyInfo);
      jest.spyOn(agencyInfoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ agencyInfo });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: agencyInfo }));
      saveSubject.complete();

      // THEN
      expect(agencyInfoFormService.getAgencyInfo).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(agencyInfoService.update).toHaveBeenCalledWith(expect.objectContaining(agencyInfo));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAgencyInfo>>();
      const agencyInfo = { id: 20439 };
      jest.spyOn(agencyInfoFormService, 'getAgencyInfo').mockReturnValue({ id: null });
      jest.spyOn(agencyInfoService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ agencyInfo: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: agencyInfo }));
      saveSubject.complete();

      // THEN
      expect(agencyInfoFormService.getAgencyInfo).toHaveBeenCalled();
      expect(agencyInfoService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAgencyInfo>>();
      const agencyInfo = { id: 20439 };
      jest.spyOn(agencyInfoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ agencyInfo });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(agencyInfoService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
