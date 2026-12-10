import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IAgencyInfo, NewAgencyInfo } from '../agency-info.model';

export type PartialUpdateAgencyInfo = Partial<IAgencyInfo> & Pick<IAgencyInfo, 'id'>;

export type EntityResponseType = HttpResponse<IAgencyInfo>;
export type EntityArrayResponseType = HttpResponse<IAgencyInfo[]>;

@Injectable({ providedIn: 'root' })
export class AgencyInfoService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/agency-infos');

  create(agencyInfo: NewAgencyInfo): Observable<EntityResponseType> {
    return this.http.post<IAgencyInfo>(this.resourceUrl, agencyInfo, { observe: 'response' });
  }

  update(agencyInfo: IAgencyInfo): Observable<EntityResponseType> {
    return this.http.put<IAgencyInfo>(`${this.resourceUrl}/${this.getAgencyInfoIdentifier(agencyInfo)}`, agencyInfo, {
      observe: 'response',
    });
  }

  partialUpdate(agencyInfo: PartialUpdateAgencyInfo): Observable<EntityResponseType> {
    return this.http.patch<IAgencyInfo>(`${this.resourceUrl}/${this.getAgencyInfoIdentifier(agencyInfo)}`, agencyInfo, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IAgencyInfo>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IAgencyInfo[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getAgencyInfoIdentifier(agencyInfo: Pick<IAgencyInfo, 'id'>): number {
    return agencyInfo.id;
  }

  compareAgencyInfo(o1: Pick<IAgencyInfo, 'id'> | null, o2: Pick<IAgencyInfo, 'id'> | null): boolean {
    return o1 && o2 ? this.getAgencyInfoIdentifier(o1) === this.getAgencyInfoIdentifier(o2) : o1 === o2;
  }

  addAgencyInfoToCollectionIfMissing<Type extends Pick<IAgencyInfo, 'id'>>(
    agencyInfoCollection: Type[],
    ...agencyInfosToCheck: (Type | null | undefined)[]
  ): Type[] {
    const agencyInfos: Type[] = agencyInfosToCheck.filter(isPresent);
    if (agencyInfos.length > 0) {
      const agencyInfoCollectionIdentifiers = agencyInfoCollection.map(agencyInfoItem => this.getAgencyInfoIdentifier(agencyInfoItem));
      const agencyInfosToAdd = agencyInfos.filter(agencyInfoItem => {
        const agencyInfoIdentifier = this.getAgencyInfoIdentifier(agencyInfoItem);
        if (agencyInfoCollectionIdentifiers.includes(agencyInfoIdentifier)) {
          return false;
        }
        agencyInfoCollectionIdentifiers.push(agencyInfoIdentifier);
        return true;
      });
      return [...agencyInfosToAdd, ...agencyInfoCollection];
    }
    return agencyInfoCollection;
  }
}
