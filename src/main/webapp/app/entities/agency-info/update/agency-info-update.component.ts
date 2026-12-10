import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { AlertError } from 'app/shared/alert/alert-error.model';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { AgencyInfoService } from '../service/agency-info.service';
import { IAgencyInfo } from '../agency-info.model';
import { AgencyInfoFormGroup, AgencyInfoFormService } from './agency-info-form.service';

@Component({
  selector: 'jhi-agency-info-update',
  templateUrl: './agency-info-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class AgencyInfoUpdateComponent implements OnInit {
  isSaving = false;
  agencyInfo: IAgencyInfo | null = null;

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected agencyInfoService = inject(AgencyInfoService);
  protected agencyInfoFormService = inject(AgencyInfoFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: AgencyInfoFormGroup = this.agencyInfoFormService.createAgencyInfoFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ agencyInfo }) => {
      this.agencyInfo = agencyInfo;
      if (agencyInfo) {
        this.updateForm(agencyInfo);
      }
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
    const agencyInfo = this.agencyInfoFormService.getAgencyInfo(this.editForm);
    if (agencyInfo.id !== null) {
      this.subscribeToSaveResponse(this.agencyInfoService.update(agencyInfo));
    } else {
      this.subscribeToSaveResponse(this.agencyInfoService.create(agencyInfo));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IAgencyInfo>>): void {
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

  protected updateForm(agencyInfo: IAgencyInfo): void {
    this.agencyInfo = agencyInfo;
    this.agencyInfoFormService.resetForm(this.editForm, agencyInfo);
  }
}
