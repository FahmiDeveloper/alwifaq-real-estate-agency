import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { DistrictDetailComponent } from './district-detail.component';

describe('District Management Detail Component', () => {
  let comp: DistrictDetailComponent;
  let fixture: ComponentFixture<DistrictDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DistrictDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./district-detail.component').then(m => m.DistrictDetailComponent),
              resolve: { district: () => of({ id: 3566 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(DistrictDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(DistrictDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load district on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', DistrictDetailComponent);

      // THEN
      expect(instance.district()).toEqual(expect.objectContaining({ id: 3566 }));
    });
  });

  describe('PreviousState', () => {
    it('should navigate to previous state', () => {
      jest.spyOn(window.history, 'back');
      comp.previousState();
      expect(window.history.back).toHaveBeenCalled();
    });
  });
});
