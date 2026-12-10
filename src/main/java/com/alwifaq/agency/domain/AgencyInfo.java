package com.alwifaq.agency.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A AgencyInfo.
 */
@Entity
@Table(name = "agency_info")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AgencyInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 150)
    @Column(name = "name", length = 150, nullable = false)
    private String name;

    @Size(max = 300)
    @Column(name = "logo_url", length = 300)
    private String logoUrl;

    @Size(max = 300)
    @Column(name = "header_photo_url", length = 300)
    private String headerPhotoUrl;

    @Size(max = 20)
    @Column(name = "phone", length = 20)
    private String phone;

    @Size(max = 20)
    @Column(name = "whatsapp_number", length = 20)
    private String whatsappNumber;

    @Size(max = 255)
    @Column(name = "address", length = 255)
    private String address;

    @Lob
    @Column(name = "opening_hours")
    private String openingHours;

    @Lob
    @Column(name = "about_text")
    private String aboutText;

    @DecimalMin(value = "-90")
    @DecimalMax(value = "90")
    @Column(name = "latitude")
    private Double latitude;

    @DecimalMin(value = "-180")
    @DecimalMax(value = "180")
    @Column(name = "longitude")
    private Double longitude;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public AgencyInfo id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public AgencyInfo name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public AgencyInfo logoUrl(String logoUrl) {
        this.setLogoUrl(logoUrl);
        return this;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getHeaderPhotoUrl() {
        return this.headerPhotoUrl;
    }

    public AgencyInfo headerPhotoUrl(String headerPhotoUrl) {
        this.setHeaderPhotoUrl(headerPhotoUrl);
        return this;
    }

    public void setHeaderPhotoUrl(String headerPhotoUrl) {
        this.headerPhotoUrl = headerPhotoUrl;
    }

    public String getPhone() {
        return this.phone;
    }

    public AgencyInfo phone(String phone) {
        this.setPhone(phone);
        return this;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getWhatsappNumber() {
        return this.whatsappNumber;
    }

    public AgencyInfo whatsappNumber(String whatsappNumber) {
        this.setWhatsappNumber(whatsappNumber);
        return this;
    }

    public void setWhatsappNumber(String whatsappNumber) {
        this.whatsappNumber = whatsappNumber;
    }

    public String getAddress() {
        return this.address;
    }

    public AgencyInfo address(String address) {
        this.setAddress(address);
        return this;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getOpeningHours() {
        return this.openingHours;
    }

    public AgencyInfo openingHours(String openingHours) {
        this.setOpeningHours(openingHours);
        return this;
    }

    public void setOpeningHours(String openingHours) {
        this.openingHours = openingHours;
    }

    public String getAboutText() {
        return this.aboutText;
    }

    public AgencyInfo aboutText(String aboutText) {
        this.setAboutText(aboutText);
        return this;
    }

    public void setAboutText(String aboutText) {
        this.aboutText = aboutText;
    }

    public Double getLatitude() {
        return this.latitude;
    }

    public AgencyInfo latitude(Double latitude) {
        this.setLatitude(latitude);
        return this;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return this.longitude;
    }

    public AgencyInfo longitude(Double longitude) {
        this.setLongitude(longitude);
        return this;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgencyInfo)) {
            return false;
        }
        return getId() != null && getId().equals(((AgencyInfo) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgencyInfo{" +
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
