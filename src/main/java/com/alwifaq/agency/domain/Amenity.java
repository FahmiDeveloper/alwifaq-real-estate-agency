package com.alwifaq.agency.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Amenity.
 */
@Entity
@Table(name = "amenity")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Amenity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(min = 2, max = 100)
    @Column(name = "label", length = 100, nullable = false, unique = true)
    private String label;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "amenities")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "city", "district", "createdBy", "amenities" }, allowSetters = true)
    private Set<Property> properties = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Amenity id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLabel() {
        return this.label;
    }

    public Amenity label(String label) {
        this.setLabel(label);
        return this;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Set<Property> getProperties() {
        return this.properties;
    }

    public void setProperties(Set<Property> properties) {
        if (this.properties != null) {
            this.properties.forEach(i -> i.removeAmenity(this));
        }
        if (properties != null) {
            properties.forEach(i -> i.addAmenity(this));
        }
        this.properties = properties;
    }

    public Amenity properties(Set<Property> properties) {
        this.setProperties(properties);
        return this;
    }

    public Amenity addProperty(Property property) {
        this.properties.add(property);
        property.getAmenities().add(this);
        return this;
    }

    public Amenity removeProperty(Property property) {
        this.properties.remove(property);
        property.getAmenities().remove(this);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Amenity)) {
            return false;
        }
        return getId() != null && getId().equals(((Amenity) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Amenity{" +
            "id=" + getId() +
            ", label='" + getLabel() + "'" +
            "}";
    }
}
