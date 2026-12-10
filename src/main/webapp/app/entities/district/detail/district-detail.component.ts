import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IDistrict } from '../district.model';

@Component({
  selector: 'jhi-district-detail',
  templateUrl: './district-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class DistrictDetailComponent {
  district = input<IDistrict | null>(null);

  previousState(): void {
    window.history.back();
  }
}
