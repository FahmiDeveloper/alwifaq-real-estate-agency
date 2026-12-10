package com.alwifaq.agency.domain;

import static com.alwifaq.agency.domain.AmenityTestSamples.*;
import static com.alwifaq.agency.domain.CityTestSamples.*;
import static com.alwifaq.agency.domain.DistrictTestSamples.*;
import static com.alwifaq.agency.domain.PropertyTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.alwifaq.agency.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class PropertyTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Property.class);
        Property property1 = getPropertySample1();
        Property property2 = new Property();
        assertThat(property1).isNotEqualTo(property2);

        property2.setId(property1.getId());
        assertThat(property1).isEqualTo(property2);

        property2 = getPropertySample2();
        assertThat(property1).isNotEqualTo(property2);
    }

    @Test
    void cityTest() {
        Property property = getPropertyRandomSampleGenerator();
        City cityBack = getCityRandomSampleGenerator();

        property.setCity(cityBack);
        assertThat(property.getCity()).isEqualTo(cityBack);

        property.city(null);
        assertThat(property.getCity()).isNull();
    }

    @Test
    void districtTest() {
        Property property = getPropertyRandomSampleGenerator();
        District districtBack = getDistrictRandomSampleGenerator();

        property.setDistrict(districtBack);
        assertThat(property.getDistrict()).isEqualTo(districtBack);

        property.district(null);
        assertThat(property.getDistrict()).isNull();
    }

    @Test
    void amenityTest() {
        Property property = getPropertyRandomSampleGenerator();
        Amenity amenityBack = getAmenityRandomSampleGenerator();

        property.addAmenity(amenityBack);
        assertThat(property.getAmenities()).containsOnly(amenityBack);

        property.removeAmenity(amenityBack);
        assertThat(property.getAmenities()).doesNotContain(amenityBack);

        property.amenities(new HashSet<>(Set.of(amenityBack)));
        assertThat(property.getAmenities()).containsOnly(amenityBack);

        property.setAmenities(new HashSet<>());
        assertThat(property.getAmenities()).doesNotContain(amenityBack);
    }
}
