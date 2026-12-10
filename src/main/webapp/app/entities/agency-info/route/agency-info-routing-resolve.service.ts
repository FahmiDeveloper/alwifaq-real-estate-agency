import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IAgencyInfo } from '../agency-info.model';
import { AgencyInfoService } from '../service/agency-info.service';

const agencyInfoResolve = (route: ActivatedRouteSnapshot): Observable<null | IAgencyInfo> => {
  const id = route.params.id;
  if (id) {
    return inject(AgencyInfoService)
      .find(id)
      .pipe(
        mergeMap((agencyInfo: HttpResponse<IAgencyInfo>) => {
          if (agencyInfo.body) {
            return of(agencyInfo.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default agencyInfoResolve;
