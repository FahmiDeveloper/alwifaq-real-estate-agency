import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IAmenity } from '../amenity.model';
import { AmenityService } from '../service/amenity.service';

@Component({
  templateUrl: './amenity-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class AmenityDeleteDialogComponent {
  amenity?: IAmenity;

  protected amenityService = inject(AmenityService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.amenityService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
