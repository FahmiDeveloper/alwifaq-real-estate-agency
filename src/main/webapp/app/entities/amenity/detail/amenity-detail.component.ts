import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IAmenity } from '../amenity.model';

@Component({
  selector: 'jhi-amenity-detail',
  templateUrl: './amenity-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class AmenityDetailComponent {
  amenity = input<IAmenity | null>(null);

  previousState(): void {
    window.history.back();
  }
}
