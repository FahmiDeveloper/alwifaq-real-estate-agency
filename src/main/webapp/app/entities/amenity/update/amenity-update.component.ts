import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IProperty } from 'app/entities/property/property.model';
import { PropertyService } from 'app/entities/property/service/property.service';
import { IAmenity } from '../amenity.model';
import { AmenityService } from '../service/amenity.service';
import { AmenityFormGroup, AmenityFormService } from './amenity-form.service';

@Component({
  selector: 'jhi-amenity-update',
  templateUrl: './amenity-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class AmenityUpdateComponent implements OnInit {
  isSaving = false;
  amenity: IAmenity | null = null;

  propertiesSharedCollection: IProperty[] = [];

  protected amenityService = inject(AmenityService);
  protected amenityFormService = inject(AmenityFormService);
  protected propertyService = inject(PropertyService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: AmenityFormGroup = this.amenityFormService.createAmenityFormGroup();

  compareProperty = (o1: IProperty | null, o2: IProperty | null): boolean => this.propertyService.compareProperty(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ amenity }) => {
      this.amenity = amenity;
      if (amenity) {
        this.updateForm(amenity);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const amenity = this.amenityFormService.getAmenity(this.editForm);
    if (amenity.id !== null) {
      this.subscribeToSaveResponse(this.amenityService.update(amenity));
    } else {
      this.subscribeToSaveResponse(this.amenityService.create(amenity));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IAmenity>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(amenity: IAmenity): void {
    this.amenity = amenity;
    this.amenityFormService.resetForm(this.editForm, amenity);

    this.propertiesSharedCollection = this.propertyService.addPropertyToCollectionIfMissing<IProperty>(
      this.propertiesSharedCollection,
      ...(amenity.properties ?? []),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.propertyService
      .query()
      .pipe(map((res: HttpResponse<IProperty[]>) => res.body ?? []))
      .pipe(
        map((properties: IProperty[]) =>
          this.propertyService.addPropertyToCollectionIfMissing<IProperty>(properties, ...(this.amenity?.properties ?? [])),
        ),
      )
      .subscribe((properties: IProperty[]) => (this.propertiesSharedCollection = properties));
  }
}
