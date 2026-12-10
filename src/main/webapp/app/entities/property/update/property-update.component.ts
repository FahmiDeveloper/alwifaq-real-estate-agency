import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { AlertError } from 'app/shared/alert/alert-error.model';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { ICity } from 'app/entities/city/city.model';
import { CityService } from 'app/entities/city/service/city.service';
import { IDistrict } from 'app/entities/district/district.model';
import { DistrictService } from 'app/entities/district/service/district.service';
import { IUser } from 'app/entities/user/user.model';
import { UserService } from 'app/entities/user/service/user.service';
import { IAmenity } from 'app/entities/amenity/amenity.model';
import { AmenityService } from 'app/entities/amenity/service/amenity.service';
import { OfferType } from 'app/entities/enumerations/offer-type.model';
import { PropertyType } from 'app/entities/enumerations/property-type.model';
import { PublicationStatus } from 'app/entities/enumerations/publication-status.model';
import { AvailabilityStatus } from 'app/entities/enumerations/availability-status.model';
import { PropertyService } from '../service/property.service';
import { IProperty } from '../property.model';
import { PropertyFormGroup, PropertyFormService } from './property-form.service';

@Component({
  selector: 'jhi-property-update',
  templateUrl: './property-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class PropertyUpdateComponent implements OnInit {
  isSaving = false;
  property: IProperty | null = null;
  offerTypeValues = Object.keys(OfferType);
  propertyTypeValues = Object.keys(PropertyType);
  publicationStatusValues = Object.keys(PublicationStatus);
  availabilityStatusValues = Object.keys(AvailabilityStatus);

  citiesSharedCollection: ICity[] = [];
  districtsSharedCollection: IDistrict[] = [];
  usersSharedCollection: IUser[] = [];
  amenitiesSharedCollection: IAmenity[] = [];

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected propertyService = inject(PropertyService);
  protected propertyFormService = inject(PropertyFormService);
  protected cityService = inject(CityService);
  protected districtService = inject(DistrictService);
  protected userService = inject(UserService);
  protected amenityService = inject(AmenityService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: PropertyFormGroup = this.propertyFormService.createPropertyFormGroup();

  compareCity = (o1: ICity | null, o2: ICity | null): boolean => this.cityService.compareCity(o1, o2);

  compareDistrict = (o1: IDistrict | null, o2: IDistrict | null): boolean => this.districtService.compareDistrict(o1, o2);

  compareUser = (o1: IUser | null, o2: IUser | null): boolean => this.userService.compareUser(o1, o2);

  compareAmenity = (o1: IAmenity | null, o2: IAmenity | null): boolean => this.amenityService.compareAmenity(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ property }) => {
      this.property = property;
      if (property) {
        this.updateForm(property);
      }

      this.loadRelationshipsOptions();
    });
  }

  byteSize(base64String: string): string {
    return this.dataUtils.byteSize(base64String);
  }

  openFile(base64String: string, contentType: string | null | undefined): void {
    this.dataUtils.openFile(base64String, contentType);
  }

  setFileData(event: Event, field: string, isImage: boolean): void {
    this.dataUtils.loadFileToForm(event, this.editForm, field, isImage).subscribe({
      error: (err: FileLoadError) =>
        this.eventManager.broadcast(
          new EventWithContent<AlertError>('alwifaqRealEstateAgencyApp.error', { ...err, key: `error.file.${err.key}` }),
        ),
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const property = this.propertyFormService.getProperty(this.editForm);
    if (property.id !== null) {
      this.subscribeToSaveResponse(this.propertyService.update(property));
    } else {
      this.subscribeToSaveResponse(this.propertyService.create(property));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IProperty>>): void {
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

  protected updateForm(property: IProperty): void {
    this.property = property;
    this.propertyFormService.resetForm(this.editForm, property);

    this.citiesSharedCollection = this.cityService.addCityToCollectionIfMissing<ICity>(this.citiesSharedCollection, property.city);
    this.districtsSharedCollection = this.districtService.addDistrictToCollectionIfMissing<IDistrict>(
      this.districtsSharedCollection,
      property.district,
    );
    this.usersSharedCollection = this.userService.addUserToCollectionIfMissing<IUser>(this.usersSharedCollection, property.createdBy);
    this.amenitiesSharedCollection = this.amenityService.addAmenityToCollectionIfMissing<IAmenity>(
      this.amenitiesSharedCollection,
      ...(property.amenities ?? []),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.cityService
      .query()
      .pipe(map((res: HttpResponse<ICity[]>) => res.body ?? []))
      .pipe(map((cities: ICity[]) => this.cityService.addCityToCollectionIfMissing<ICity>(cities, this.property?.city)))
      .subscribe((cities: ICity[]) => (this.citiesSharedCollection = cities));

    this.districtService
      .query()
      .pipe(map((res: HttpResponse<IDistrict[]>) => res.body ?? []))
      .pipe(
        map((districts: IDistrict[]) =>
          this.districtService.addDistrictToCollectionIfMissing<IDistrict>(districts, this.property?.district),
        ),
      )
      .subscribe((districts: IDistrict[]) => (this.districtsSharedCollection = districts));

    this.userService
      .query()
      .pipe(map((res: HttpResponse<IUser[]>) => res.body ?? []))
      .pipe(map((users: IUser[]) => this.userService.addUserToCollectionIfMissing<IUser>(users, this.property?.createdBy)))
      .subscribe((users: IUser[]) => (this.usersSharedCollection = users));

    this.amenityService
      .query()
      .pipe(map((res: HttpResponse<IAmenity[]>) => res.body ?? []))
      .pipe(
        map((amenities: IAmenity[]) =>
          this.amenityService.addAmenityToCollectionIfMissing<IAmenity>(amenities, ...(this.property?.amenities ?? [])),
        ),
      )
      .subscribe((amenities: IAmenity[]) => (this.amenitiesSharedCollection = amenities));
  }
}
