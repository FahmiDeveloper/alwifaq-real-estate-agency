import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IInquiry, NewInquiry } from '../inquiry.model';

export type PartialUpdateInquiry = Partial<IInquiry> & Pick<IInquiry, 'id'>;

type RestOf<T extends IInquiry | NewInquiry> = Omit<T, 'createdAt'> & {
  createdAt?: string | null;
};

export type RestInquiry = RestOf<IInquiry>;

export type NewRestInquiry = RestOf<NewInquiry>;

export type PartialUpdateRestInquiry = RestOf<PartialUpdateInquiry>;

export type EntityResponseType = HttpResponse<IInquiry>;
export type EntityArrayResponseType = HttpResponse<IInquiry[]>;

@Injectable({ providedIn: 'root' })
export class InquiryService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/inquiries');

  create(inquiry: NewInquiry): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(inquiry);
    return this.http
      .post<RestInquiry>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(inquiry: IInquiry): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(inquiry);
    return this.http
      .put<RestInquiry>(`${this.resourceUrl}/${this.getInquiryIdentifier(inquiry)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(inquiry: PartialUpdateInquiry): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(inquiry);
    return this.http
      .patch<RestInquiry>(`${this.resourceUrl}/${this.getInquiryIdentifier(inquiry)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestInquiry>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestInquiry[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getInquiryIdentifier(inquiry: Pick<IInquiry, 'id'>): number {
    return inquiry.id;
  }

  compareInquiry(o1: Pick<IInquiry, 'id'> | null, o2: Pick<IInquiry, 'id'> | null): boolean {
    return o1 && o2 ? this.getInquiryIdentifier(o1) === this.getInquiryIdentifier(o2) : o1 === o2;
  }

  addInquiryToCollectionIfMissing<Type extends Pick<IInquiry, 'id'>>(
    inquiryCollection: Type[],
    ...inquiriesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const inquiries: Type[] = inquiriesToCheck.filter(isPresent);
    if (inquiries.length > 0) {
      const inquiryCollectionIdentifiers = inquiryCollection.map(inquiryItem => this.getInquiryIdentifier(inquiryItem));
      const inquiriesToAdd = inquiries.filter(inquiryItem => {
        const inquiryIdentifier = this.getInquiryIdentifier(inquiryItem);
        if (inquiryCollectionIdentifiers.includes(inquiryIdentifier)) {
          return false;
        }
        inquiryCollectionIdentifiers.push(inquiryIdentifier);
        return true;
      });
      return [...inquiriesToAdd, ...inquiryCollection];
    }
    return inquiryCollection;
  }

  protected convertDateFromClient<T extends IInquiry | NewInquiry | PartialUpdateInquiry>(inquiry: T): RestOf<T> {
    return {
      ...inquiry,
      createdAt: inquiry.createdAt?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restInquiry: RestInquiry): IInquiry {
    return {
      ...restInquiry,
      createdAt: restInquiry.createdAt ? dayjs(restInquiry.createdAt) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestInquiry>): HttpResponse<IInquiry> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestInquiry[]>): HttpResponse<IInquiry[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
