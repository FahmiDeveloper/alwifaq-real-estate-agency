import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IAgencyInfo } from '../agency-info.model';
import { AgencyInfoService } from '../service/agency-info.service';

@Component({
  templateUrl: './agency-info-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class AgencyInfoDeleteDialogComponent {
  agencyInfo?: IAgencyInfo;

  protected agencyInfoService = inject(AgencyInfoService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.agencyInfoService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
