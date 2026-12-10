import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IAmenity } from '../amenity.model';
import { AmenityService } from '../service/amenity.service';

const amenityResolve = (route: ActivatedRouteSnapshot): Observable<null | IAmenity> => {
  const id = route.params.id;
  if (id) {
    return inject(AmenityService)
      .find(id)
      .pipe(
        mergeMap((amenity: HttpResponse<IAmenity>) => {
          if (amenity.body) {
            return of(amenity.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default amenityResolve;
