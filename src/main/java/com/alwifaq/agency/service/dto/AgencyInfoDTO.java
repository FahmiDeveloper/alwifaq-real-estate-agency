package com.alwifaq.agency.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.alwifaq.agency.domain.AgencyInfo} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AgencyInfoDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 150)
    private String name;

    @Size(max = 300)
    private String logoUrl;

    @Size(max = 300)
    private String headerPhotoUrl;

    @Size(max = 20)
    private String phone;

    @Size(max = 20)
    private String whatsappNumber;

    @Size(max = 255)
    private String address;

    @Lob
    private String openingHours;

    @Lob
    private String aboutText;

    @DecimalMin(value = "-90")
    @DecimalMax(value = "90")
    private Double latitude;

    @DecimalMin(value = "-180")
    @DecimalMax(value = "180")
    private Double longitude;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getHeaderPhotoUrl() {
        return headerPhotoUrl;
    }

    public void setHeaderPhotoUrl(String headerPhotoUrl) {
        this.headerPhotoUrl = headerPhotoUrl;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getWhatsappNumber() {
        return whatsappNumber;
    }

    public void setWhatsappNumber(String whatsappNumber) {
        this.whatsappNumber = whatsappNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getOpeningHours() {
        return openingHours;
    }

    public void setOpeningHours(String openingHours) {
        this.openingHours = openingHours;
    }

    public String getAboutText() {
        return aboutText;
    }

    public void setAboutText(String aboutText) {
        this.aboutText = aboutText;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgencyInfoDTO)) {
            return false;
        }

        AgencyInfoDTO agencyInfoDTO = (AgencyInfoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, agencyInfoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgencyInfoDTO{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", logoUrl='" + getLogoUrl() + "'" +
            ", headerPhotoUrl='" + getHeaderPhotoUrl() + "'" +
            ", phone='" + getPhone() + "'" +
            ", whatsappNumber='" + getWhatsappNumber() + "'" +
            ", address='" + getAddress() + "'" +
            ", openingHours='" + getOpeningHours() + "'" +
            ", aboutText='" + getAboutText() + "'" +
            ", latitude=" + getLatitude() +
            ", longitude=" + getLongitude() +
            "}";
    }
}
