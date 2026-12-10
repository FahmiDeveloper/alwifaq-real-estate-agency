package com.alwifaq.agency.service.criteria;

import com.alwifaq.agency.domain.enumeration.AvailabilityStatus;
import com.alwifaq.agency.domain.enumeration.OfferType;
import com.alwifaq.agency.domain.enumeration.PropertyType;
import com.alwifaq.agency.domain.enumeration.PublicationStatus;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.alwifaq.agency.domain.Property} entity. This class is used
 * in {@link com.alwifaq.agency.web.rest.PropertyResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /properties?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PropertyCriteria implements Serializable, Criteria {

    /**
     * Class for filtering OfferType
     */
    public static class OfferTypeFilter extends Filter<OfferType> {

        public OfferTypeFilter() {}

        public OfferTypeFilter(OfferTypeFilter filter) {
            super(filter);
        }

        @Override
        public OfferTypeFilter copy() {
            return new OfferTypeFilter(this);
        }
    }

    /**
     * Class for filtering PropertyType
     */
    public static class PropertyTypeFilter extends Filter<PropertyType> {

        public PropertyTypeFilter() {}

        public PropertyTypeFilter(PropertyTypeFilter filter) {
            super(filter);
        }

        @Override
        public PropertyTypeFilter copy() {
            return new PropertyTypeFilter(this);
        }
    }

    /**
     * Class for filtering PublicationStatus
     */
    public static class PublicationStatusFilter extends Filter<PublicationStatus> {

        public PublicationStatusFilter() {}

        public PublicationStatusFilter(PublicationStatusFilter filter) {
            super(filter);
        }

        @Override
        public PublicationStatusFilter copy() {
            return new PublicationStatusFilter(this);
        }
    }

    /**
     * Class for filtering AvailabilityStatus
     */
    public static class AvailabilityStatusFilter extends Filter<AvailabilityStatus> {

        public AvailabilityStatusFilter() {}

        public AvailabilityStatusFilter(AvailabilityStatusFilter filter) {
            super(filter);
        }

        @Override
        public AvailabilityStatusFilter copy() {
            return new AvailabilityStatusFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter reference;

    private StringFilter title;

    private OfferTypeFilter offerType;

    private PropertyTypeFilter propertyType;

    private BigDecimalFilter price;

    private DoubleFilter area;

    private IntegerFilter bedroomCount;

    private StringFilter address;

    private DoubleFilter latitude;

    private DoubleFilter longitude;

    private PublicationStatusFilter publicationStatus;

    private AvailabilityStatusFilter availabilityStatus;

    private BooleanFilter featured;

    private IntegerFilter viewCount;

    private InstantFilter createdAt;

    private InstantFilter publishedAt;

    private InstantFilter updatedAt;

    private LongFilter cityId;

    private LongFilter districtId;

    private LongFilter createdById;

    private LongFilter amenityId;

    private Boolean distinct;

    public PropertyCriteria() {}

    public PropertyCriteria(PropertyCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.reference = other.optionalReference().map(StringFilter::copy).orElse(null);
        this.title = other.optionalTitle().map(StringFilter::copy).orElse(null);
        this.offerType = other.optionalOfferType().map(OfferTypeFilter::copy).orElse(null);
        this.propertyType = other.optionalPropertyType().map(PropertyTypeFilter::copy).orElse(null);
        this.price = other.optionalPrice().map(BigDecimalFilter::copy).orElse(null);
        this.area = other.optionalArea().map(DoubleFilter::copy).orElse(null);
        this.bedroomCount = other.optionalBedroomCount().map(IntegerFilter::copy).orElse(null);
        this.address = other.optionalAddress().map(StringFilter::copy).orElse(null);
        this.latitude = other.optionalLatitude().map(DoubleFilter::copy).orElse(null);
        this.longitude = other.optionalLongitude().map(DoubleFilter::copy).orElse(null);
        this.publicationStatus = other.optionalPublicationStatus().map(PublicationStatusFilter::copy).orElse(null);
        this.availabilityStatus = other.optionalAvailabilityStatus().map(AvailabilityStatusFilter::copy).orElse(null);
        this.featured = other.optionalFeatured().map(BooleanFilter::copy).orElse(null);
        this.viewCount = other.optionalViewCount().map(IntegerFilter::copy).orElse(null);
        this.createdAt = other.optionalCreatedAt().map(InstantFilter::copy).orElse(null);
        this.publishedAt = other.optionalPublishedAt().map(InstantFilter::copy).orElse(null);
        this.updatedAt = other.optionalUpdatedAt().map(InstantFilter::copy).orElse(null);
        this.cityId = other.optionalCityId().map(LongFilter::copy).orElse(null);
        this.districtId = other.optionalDistrictId().map(LongFilter::copy).orElse(null);
        this.createdById = other.optionalCreatedById().map(LongFilter::copy).orElse(null);
        this.amenityId = other.optionalAmenityId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public PropertyCriteria copy() {
        return new PropertyCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getReference() {
        return reference;
    }

    public Optional<StringFilter> optionalReference() {
        return Optional.ofNullable(reference);
    }

    public StringFilter reference() {
        if (reference == null) {
            setReference(new StringFilter());
        }
        return reference;
    }

    public void setReference(StringFilter reference) {
        this.reference = reference;
    }

    public StringFilter getTitle() {
        return title;
    }

    public Optional<StringFilter> optionalTitle() {
        return Optional.ofNullable(title);
    }

    public StringFilter title() {
        if (title == null) {
            setTitle(new StringFilter());
        }
        return title;
    }

    public void setTitle(StringFilter title) {
        this.title = title;
    }

    public OfferTypeFilter getOfferType() {
        return offerType;
    }

    public Optional<OfferTypeFilter> optionalOfferType() {
        return Optional.ofNullable(offerType);
    }

    public OfferTypeFilter offerType() {
        if (offerType == null) {
            setOfferType(new OfferTypeFilter());
        }
        return offerType;
    }

    public void setOfferType(OfferTypeFilter offerType) {
        this.offerType = offerType;
    }

    public PropertyTypeFilter getPropertyType() {
        return propertyType;
    }

    public Optional<PropertyTypeFilter> optionalPropertyType() {
        return Optional.ofNullable(propertyType);
    }

    public PropertyTypeFilter propertyType() {
        if (propertyType == null) {
            setPropertyType(new PropertyTypeFilter());
        }
        return propertyType;
    }

    public void setPropertyType(PropertyTypeFilter propertyType) {
        this.propertyType = propertyType;
    }

    public BigDecimalFilter getPrice() {
        return price;
    }

    public Optional<BigDecimalFilter> optionalPrice() {
        return Optional.ofNullable(price);
    }

    public BigDecimalFilter price() {
        if (price == null) {
            setPrice(new BigDecimalFilter());
        }
        return price;
    }

    public void setPrice(BigDecimalFilter price) {
        this.price = price;
    }

    public DoubleFilter getArea() {
        return area;
    }

    public Optional<DoubleFilter> optionalArea() {
        return Optional.ofNullable(area);
    }

    public DoubleFilter area() {
        if (area == null) {
            setArea(new DoubleFilter());
        }
        return area;
    }

    public void setArea(DoubleFilter area) {
        this.area = area;
    }

    public IntegerFilter getBedroomCount() {
        return bedroomCount;
    }

    public Optional<IntegerFilter> optionalBedroomCount() {
        return Optional.ofNullable(bedroomCount);
    }

    public IntegerFilter bedroomCount() {
        if (bedroomCount == null) {
            setBedroomCount(new IntegerFilter());
        }
        return bedroomCount;
    }

    public void setBedroomCount(IntegerFilter bedroomCount) {
        this.bedroomCount = bedroomCount;
    }

    public StringFilter getAddress() {
        return address;
    }

    public Optional<StringFilter> optionalAddress() {
        return Optional.ofNullable(address);
    }

    public StringFilter address() {
        if (address == null) {
            setAddress(new StringFilter());
        }
        return address;
    }

    public void setAddress(StringFilter address) {
        this.address = address;
    }

    public DoubleFilter getLatitude() {
        return latitude;
    }

    public Optional<DoubleFilter> optionalLatitude() {
        return Optional.ofNullable(latitude);
    }

    public DoubleFilter latitude() {
        if (latitude == null) {
            setLatitude(new DoubleFilter());
        }
        return latitude;
    }

    public void setLatitude(DoubleFilter latitude) {
        this.latitude = latitude;
    }

    public DoubleFilter getLongitude() {
        return longitude;
    }

    public Optional<DoubleFilter> optionalLongitude() {
        return Optional.ofNullable(longitude);
    }

    public DoubleFilter longitude() {
        if (longitude == null) {
            setLongitude(new DoubleFilter());
        }
        return longitude;
    }

    public void setLongitude(DoubleFilter longitude) {
        this.longitude = longitude;
    }

    public PublicationStatusFilter getPublicationStatus() {
        return publicationStatus;
    }

    public Optional<PublicationStatusFilter> optionalPublicationStatus() {
        return Optional.ofNullable(publicationStatus);
    }

    public PublicationStatusFilter publicationStatus() {
        if (publicationStatus == null) {
            setPublicationStatus(new PublicationStatusFilter());
        }
        return publicationStatus;
    }

    public void setPublicationStatus(PublicationStatusFilter publicationStatus) {
        this.publicationStatus = publicationStatus;
    }

    public AvailabilityStatusFilter getAvailabilityStatus() {
        return availabilityStatus;
    }

    public Optional<AvailabilityStatusFilter> optionalAvailabilityStatus() {
        return Optional.ofNullable(availabilityStatus);
    }

    public AvailabilityStatusFilter availabilityStatus() {
        if (availabilityStatus == null) {
            setAvailabilityStatus(new AvailabilityStatusFilter());
        }
        return availabilityStatus;
    }

    public void setAvailabilityStatus(AvailabilityStatusFilter availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    public BooleanFilter getFeatured() {
        return featured;
    }

    public Optional<BooleanFilter> optionalFeatured() {
        return Optional.ofNullable(featured);
    }

    public BooleanFilter featured() {
        if (featured == null) {
            setFeatured(new BooleanFilter());
        }
        return featured;
    }

    public void setFeatured(BooleanFilter featured) {
        this.featured = featured;
    }

    public IntegerFilter getViewCount() {
        return viewCount;
    }

    public Optional<IntegerFilter> optionalViewCount() {
        return Optional.ofNullable(viewCount);
    }

    public IntegerFilter viewCount() {
        if (viewCount == null) {
            setViewCount(new IntegerFilter());
        }
        return viewCount;
    }

    public void setViewCount(IntegerFilter viewCount) {
        this.viewCount = viewCount;
    }

    public InstantFilter getCreatedAt() {
        return createdAt;
    }

    public Optional<InstantFilter> optionalCreatedAt() {
        return Optional.ofNullable(createdAt);
    }

    public InstantFilter createdAt() {
        if (createdAt == null) {
            setCreatedAt(new InstantFilter());
        }
        return createdAt;
    }

    public void setCreatedAt(InstantFilter createdAt) {
        this.createdAt = createdAt;
    }

    public InstantFilter getPublishedAt() {
        return publishedAt;
    }

    public Optional<InstantFilter> optionalPublishedAt() {
        return Optional.ofNullable(publishedAt);
    }

    public InstantFilter publishedAt() {
        if (publishedAt == null) {
            setPublishedAt(new InstantFilter());
        }
        return publishedAt;
    }

    public void setPublishedAt(InstantFilter publishedAt) {
        this.publishedAt = publishedAt;
    }

    public InstantFilter getUpdatedAt() {
        return updatedAt;
    }

    public Optional<InstantFilter> optionalUpdatedAt() {
        return Optional.ofNullable(updatedAt);
    }

    public InstantFilter updatedAt() {
        if (updatedAt == null) {
            setUpdatedAt(new InstantFilter());
        }
        return updatedAt;
    }

    public void setUpdatedAt(InstantFilter updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LongFilter getCityId() {
        return cityId;
    }

    public Optional<LongFilter> optionalCityId() {
        return Optional.ofNullable(cityId);
    }

    public LongFilter cityId() {
        if (cityId == null) {
            setCityId(new LongFilter());
        }
        return cityId;
    }

    public void setCityId(LongFilter cityId) {
        this.cityId = cityId;
    }

    public LongFilter getDistrictId() {
        return districtId;
    }

    public Optional<LongFilter> optionalDistrictId() {
        return Optional.ofNullable(districtId);
    }

    public LongFilter districtId() {
        if (districtId == null) {
            setDistrictId(new LongFilter());
        }
        return districtId;
    }

    public void setDistrictId(LongFilter districtId) {
        this.districtId = districtId;
    }

    public LongFilter getCreatedById() {
        return createdById;
    }

    public Optional<LongFilter> optionalCreatedById() {
        return Optional.ofNullable(createdById);
    }

    public LongFilter createdById() {
        if (createdById == null) {
            setCreatedById(new LongFilter());
        }
        return createdById;
    }

    public void setCreatedById(LongFilter createdById) {
        this.createdById = createdById;
    }

    public LongFilter getAmenityId() {
        return amenityId;
    }

    public Optional<LongFilter> optionalAmenityId() {
        return Optional.ofNullable(amenityId);
    }

    public LongFilter amenityId() {
        if (amenityId == null) {
            setAmenityId(new LongFilter());
        }
        return amenityId;
    }

    public void setAmenityId(LongFilter amenityId) {
        this.amenityId = amenityId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final PropertyCriteria that = (PropertyCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(reference, that.reference) &&
            Objects.equals(title, that.title) &&
            Objects.equals(offerType, that.offerType) &&
            Objects.equals(propertyType, that.propertyType) &&
            Objects.equals(price, that.price) &&
            Objects.equals(area, that.area) &&
            Objects.equals(bedroomCount, that.bedroomCount) &&
            Objects.equals(address, that.address) &&
            Objects.equals(latitude, that.latitude) &&
            Objects.equals(longitude, that.longitude) &&
            Objects.equals(publicationStatus, that.publicationStatus) &&
            Objects.equals(availabilityStatus, that.availabilityStatus) &&
            Objects.equals(featured, that.featured) &&
            Objects.equals(viewCount, that.viewCount) &&
            Objects.equals(createdAt, that.createdAt) &&
            Objects.equals(publishedAt, that.publishedAt) &&
            Objects.equals(updatedAt, that.updatedAt) &&
            Objects.equals(cityId, that.cityId) &&
            Objects.equals(districtId, that.districtId) &&
            Objects.equals(createdById, that.createdById) &&
            Objects.equals(amenityId, that.amenityId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            reference,
            title,
            offerType,
            propertyType,
            price,
            area,
            bedroomCount,
            address,
            latitude,
            longitude,
            publicationStatus,
            availabilityStatus,
            featured,
            viewCount,
            createdAt,
            publishedAt,
            updatedAt,
            cityId,
            districtId,
            createdById,
            amenityId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PropertyCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalReference().map(f -> "reference=" + f + ", ").orElse("") +
            optionalTitle().map(f -> "title=" + f + ", ").orElse("") +
            optionalOfferType().map(f -> "offerType=" + f + ", ").orElse("") +
            optionalPropertyType().map(f -> "propertyType=" + f + ", ").orElse("") +
            optionalPrice().map(f -> "price=" + f + ", ").orElse("") +
            optionalArea().map(f -> "area=" + f + ", ").orElse("") +
            optionalBedroomCount().map(f -> "bedroomCount=" + f + ", ").orElse("") +
            optionalAddress().map(f -> "address=" + f + ", ").orElse("") +
            optionalLatitude().map(f -> "latitude=" + f + ", ").orElse("") +
            optionalLongitude().map(f -> "longitude=" + f + ", ").orElse("") +
            optionalPublicationStatus().map(f -> "publicationStatus=" + f + ", ").orElse("") +
            optionalAvailabilityStatus().map(f -> "availabilityStatus=" + f + ", ").orElse("") +
            optionalFeatured().map(f -> "featured=" + f + ", ").orElse("") +
            optionalViewCount().map(f -> "viewCount=" + f + ", ").orElse("") +
            optionalCreatedAt().map(f -> "createdAt=" + f + ", ").orElse("") +
            optionalPublishedAt().map(f -> "publishedAt=" + f + ", ").orElse("") +
            optionalUpdatedAt().map(f -> "updatedAt=" + f + ", ").orElse("") +
            optionalCityId().map(f -> "cityId=" + f + ", ").orElse("") +
            optionalDistrictId().map(f -> "districtId=" + f + ", ").orElse("") +
            optionalCreatedById().map(f -> "createdById=" + f + ", ").orElse("") +
            optionalAmenityId().map(f -> "amenityId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
