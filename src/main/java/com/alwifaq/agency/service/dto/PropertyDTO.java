package com.alwifaq.agency.service.dto;

import com.alwifaq.agency.domain.enumeration.AvailabilityStatus;
import com.alwifaq.agency.domain.enumeration.OfferType;
import com.alwifaq.agency.domain.enumeration.PropertyType;
import com.alwifaq.agency.domain.enumeration.PublicationStatus;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.alwifaq.agency.domain.Property} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PropertyDTO implements Serializable {

    private Long id;

    @Size(max = 20)
    private String reference;

    @NotNull
    @Size(min = 2, max = 200)
    private String title;

    @Lob
    private String description;

    @NotNull
    private OfferType offerType;

    @NotNull
    private PropertyType propertyType;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal price;

    @DecimalMin(value = "0")
    private Double area;

    @Min(value = 0)
    private Integer bedroomCount;

    @Size(max = 255)
    private String address;

    @DecimalMin(value = "-90")
    @DecimalMax(value = "90")
    private Double latitude;

    @DecimalMin(value = "-180")
    @DecimalMax(value = "180")
    private Double longitude;

    @NotNull
    private PublicationStatus publicationStatus;

    @NotNull
    private AvailabilityStatus availabilityStatus;

    @NotNull
    private Boolean featured;

    @NotNull
    @Min(value = 0)
    private Integer viewCount;

    @NotNull
    private Instant createdAt;

    private Instant publishedAt;

    private Instant updatedAt;

    @NotNull
    private CityDTO city;

    private DistrictDTO district;

    private UserDTO createdBy;

    private Set<AmenityDTO> amenities = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public OfferType getOfferType() {
        return offerType;
    }

    public void setOfferType(OfferType offerType) {
        this.offerType = offerType;
    }

    public PropertyType getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(PropertyType propertyType) {
        this.propertyType = propertyType;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Double getArea() {
        return area;
    }

    public void setArea(Double area) {
        this.area = area;
    }

    public Integer getBedroomCount() {
        return bedroomCount;
    }

    public void setBedroomCount(Integer bedroomCount) {
        this.bedroomCount = bedroomCount;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public PublicationStatus getPublicationStatus() {
        return publicationStatus;
    }

    public void setPublicationStatus(PublicationStatus publicationStatus) {
        this.publicationStatus = publicationStatus;
    }

    public AvailabilityStatus getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(AvailabilityStatus availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    public Boolean getFeatured() {
        return featured;
    }

    public void setFeatured(Boolean featured) {
        this.featured = featured;
    }

    public Integer getViewCount() {
        return viewCount;
    }

    public void setViewCount(Integer viewCount) {
        this.viewCount = viewCount;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getPublishedAt() {
        return publishedAt;
    }

    public void setPublishedAt(Instant publishedAt) {
        this.publishedAt = publishedAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public CityDTO getCity() {
        return city;
    }

    public void setCity(CityDTO city) {
        this.city = city;
    }

    public DistrictDTO getDistrict() {
        return district;
    }

    public void setDistrict(DistrictDTO district) {
        this.district = district;
    }

    public UserDTO getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(UserDTO createdBy) {
        this.createdBy = createdBy;
    }

    public Set<AmenityDTO> getAmenities() {
        return amenities;
    }

    public void setAmenities(Set<AmenityDTO> amenities) {
        this.amenities = amenities;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PropertyDTO)) {
            return false;
        }

        PropertyDTO propertyDTO = (PropertyDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, propertyDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PropertyDTO{" +
            "id=" + getId() +
            ", reference='" + getReference() + "'" +
            ", title='" + getTitle() + "'" +
            ", description='" + getDescription() + "'" +
            ", offerType='" + getOfferType() + "'" +
            ", propertyType='" + getPropertyType() + "'" +
            ", price=" + getPrice() +
            ", area=" + getArea() +
            ", bedroomCount=" + getBedroomCount() +
            ", address='" + getAddress() + "'" +
            ", latitude=" + getLatitude() +
            ", longitude=" + getLongitude() +
            ", publicationStatus='" + getPublicationStatus() + "'" +
            ", availabilityStatus='" + getAvailabilityStatus() + "'" +
            ", featured='" + getFeatured() + "'" +
            ", viewCount=" + getViewCount() +
            ", createdAt='" + getCreatedAt() + "'" +
            ", publishedAt='" + getPublishedAt() + "'" +
            ", updatedAt='" + getUpdatedAt() + "'" +
            ", city=" + getCity() +
            ", district=" + getDistrict() +
            ", createdBy=" + getCreatedBy() +
            ", amenities=" + getAmenities() +
            "}";
    }
}
