package com.alwifaq.agency.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.alwifaq.agency.domain.Amenity} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AmenityDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(min = 2, max = 100)
    private String label;

    private Set<PropertyDTO> properties = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Set<PropertyDTO> getProperties() {
        return properties;
    }

    public void setProperties(Set<PropertyDTO> properties) {
        this.properties = properties;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AmenityDTO)) {
            return false;
        }

        AmenityDTO amenityDTO = (AmenityDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, amenityDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AmenityDTO{" +
            "id=" + getId() +
            ", label='" + getLabel() + "'" +
            ", properties=" + getProperties() +
            "}";
    }
}
