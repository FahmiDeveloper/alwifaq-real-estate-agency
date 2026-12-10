import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IAmenity, NewAmenity } from '../amenity.model';

export type PartialUpdateAmenity = Partial<IAmenity> & Pick<IAmenity, 'id'>;

export type EntityResponseType = HttpResponse<IAmenity>;
export type EntityArrayResponseType = HttpResponse<IAmenity[]>;

@Injectable({ providedIn: 'root' })
export class AmenityService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/amenities');

  create(amenity: NewAmenity): Observable<EntityResponseType> {
    return this.http.post<IAmenity>(this.resourceUrl, amenity, { observe: 'response' });
  }

  update(amenity: IAmenity): Observable<EntityResponseType> {
    return this.http.put<IAmenity>(`${this.resourceUrl}/${this.getAmenityIdentifier(amenity)}`, amenity, { observe: 'response' });
  }

  partialUpdate(amenity: PartialUpdateAmenity): Observable<EntityResponseType> {
    return this.http.patch<IAmenity>(`${this.resourceUrl}/${this.getAmenityIdentifier(amenity)}`, amenity, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IAmenity>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IAmenity[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getAmenityIdentifier(amenity: Pick<IAmenity, 'id'>): number {
    return amenity.id;
  }

  compareAmenity(o1: Pick<IAmenity, 'id'> | null, o2: Pick<IAmenity, 'id'> | null): boolean {
    return o1 && o2 ? this.getAmenityIdentifier(o1) === this.getAmenityIdentifier(o2) : o1 === o2;
  }

  addAmenityToCollectionIfMissing<Type extends Pick<IAmenity, 'id'>>(
    amenityCollection: Type[],
    ...amenitiesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const amenities: Type[] = amenitiesToCheck.filter(isPresent);
    if (amenities.length > 0) {
      const amenityCollectionIdentifiers = amenityCollection.map(amenityItem => this.getAmenityIdentifier(amenityItem));
      const amenitiesToAdd = amenities.filter(amenityItem => {
        const amenityIdentifier = this.getAmenityIdentifier(amenityItem);
        if (amenityCollectionIdentifiers.includes(amenityIdentifier)) {
          return false;
        }
        amenityCollectionIdentifiers.push(amenityIdentifier);
        return true;
      });
      return [...amenitiesToAdd, ...amenityCollection];
    }
    return amenityCollection;
  }
}
