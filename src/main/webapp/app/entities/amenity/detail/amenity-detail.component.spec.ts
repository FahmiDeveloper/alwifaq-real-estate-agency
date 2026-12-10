import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { AmenityDetailComponent } from './amenity-detail.component';

describe('Amenity Management Detail Component', () => {
  let comp: AmenityDetailComponent;
  let fixture: ComponentFixture<AmenityDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AmenityDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./amenity-detail.component').then(m => m.AmenityDetailComponent),
              resolve: { amenity: () => of({ id: 29889 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(AmenityDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(AmenityDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load amenity on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', AmenityDetailComponent);

      // THEN
      expect(instance.amenity()).toEqual(expect.objectContaining({ id: 29889 }));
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
