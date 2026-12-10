import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IInquiry } from '../inquiry.model';
import { InquiryService } from '../service/inquiry.service';

const inquiryResolve = (route: ActivatedRouteSnapshot): Observable<null | IInquiry> => {
  const id = route.params.id;
  if (id) {
    return inject(InquiryService)
      .find(id)
      .pipe(
        mergeMap((inquiry: HttpResponse<IInquiry>) => {
          if (inquiry.body) {
            return of(inquiry.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default inquiryResolve;
