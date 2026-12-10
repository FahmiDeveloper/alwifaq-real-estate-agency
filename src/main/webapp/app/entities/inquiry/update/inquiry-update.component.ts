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
import { IClient } from 'app/entities/client/client.model';
import { ClientService } from 'app/entities/client/service/client.service';
import { IProperty } from 'app/entities/property/property.model';
import { PropertyService } from 'app/entities/property/service/property.service';
import { IUser } from 'app/entities/user/user.model';
import { UserService } from 'app/entities/user/service/user.service';
import { InquirySource } from 'app/entities/enumerations/inquiry-source.model';
import { InquiryStatus } from 'app/entities/enumerations/inquiry-status.model';
import { InquiryService } from '../service/inquiry.service';
import { IInquiry } from '../inquiry.model';
import { InquiryFormGroup, InquiryFormService } from './inquiry-form.service';

@Component({
  selector: 'jhi-inquiry-update',
  templateUrl: './inquiry-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class InquiryUpdateComponent implements OnInit {
  isSaving = false;
  inquiry: IInquiry | null = null;
  inquirySourceValues = Object.keys(InquirySource);
  inquiryStatusValues = Object.keys(InquiryStatus);

  clientsSharedCollection: IClient[] = [];
  propertiesSharedCollection: IProperty[] = [];
  usersSharedCollection: IUser[] = [];

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected inquiryService = inject(InquiryService);
  protected inquiryFormService = inject(InquiryFormService);
  protected clientService = inject(ClientService);
  protected propertyService = inject(PropertyService);
  protected userService = inject(UserService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: InquiryFormGroup = this.inquiryFormService.createInquiryFormGroup();

  compareClient = (o1: IClient | null, o2: IClient | null): boolean => this.clientService.compareClient(o1, o2);

  compareProperty = (o1: IProperty | null, o2: IProperty | null): boolean => this.propertyService.compareProperty(o1, o2);

  compareUser = (o1: IUser | null, o2: IUser | null): boolean => this.userService.compareUser(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ inquiry }) => {
      this.inquiry = inquiry;
      if (inquiry) {
        this.updateForm(inquiry);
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
    const inquiry = this.inquiryFormService.getInquiry(this.editForm);
    if (inquiry.id !== null) {
      this.subscribeToSaveResponse(this.inquiryService.update(inquiry));
    } else {
      this.subscribeToSaveResponse(this.inquiryService.create(inquiry));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IInquiry>>): void {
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

  protected updateForm(inquiry: IInquiry): void {
    this.inquiry = inquiry;
    this.inquiryFormService.resetForm(this.editForm, inquiry);

    this.clientsSharedCollection = this.clientService.addClientToCollectionIfMissing<IClient>(this.clientsSharedCollection, inquiry.client);
    this.propertiesSharedCollection = this.propertyService.addPropertyToCollectionIfMissing<IProperty>(
      this.propertiesSharedCollection,
      inquiry.property,
    );
    this.usersSharedCollection = this.userService.addUserToCollectionIfMissing<IUser>(
      this.usersSharedCollection,
      inquiry.enteredBy,
      inquiry.processedBy,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.clientService
      .query()
      .pipe(map((res: HttpResponse<IClient[]>) => res.body ?? []))
      .pipe(map((clients: IClient[]) => this.clientService.addClientToCollectionIfMissing<IClient>(clients, this.inquiry?.client)))
      .subscribe((clients: IClient[]) => (this.clientsSharedCollection = clients));

    this.propertyService
      .query()
      .pipe(map((res: HttpResponse<IProperty[]>) => res.body ?? []))
      .pipe(
        map((properties: IProperty[]) =>
          this.propertyService.addPropertyToCollectionIfMissing<IProperty>(properties, this.inquiry?.property),
        ),
      )
      .subscribe((properties: IProperty[]) => (this.propertiesSharedCollection = properties));

    this.userService
      .query()
      .pipe(map((res: HttpResponse<IUser[]>) => res.body ?? []))
      .pipe(
        map((users: IUser[]) =>
          this.userService.addUserToCollectionIfMissing<IUser>(users, this.inquiry?.enteredBy, this.inquiry?.processedBy),
        ),
      )
      .subscribe((users: IUser[]) => (this.usersSharedCollection = users));
  }
}
