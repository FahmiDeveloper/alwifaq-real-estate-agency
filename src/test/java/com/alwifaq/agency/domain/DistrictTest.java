package com.alwifaq.agency.domain;

import static com.alwifaq.agency.domain.CityTestSamples.*;
import static com.alwifaq.agency.domain.DistrictTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.alwifaq.agency.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DistrictTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(District.class);
        District district1 = getDistrictSample1();
        District district2 = new District();
        assertThat(district1).isNotEqualTo(district2);

        district2.setId(district1.getId());
        assertThat(district1).isEqualTo(district2);

        district2 = getDistrictSample2();
        assertThat(district1).isNotEqualTo(district2);
    }

    @Test
    void cityTest() {
        District district = getDistrictRandomSampleGenerator();
        City cityBack = getCityRandomSampleGenerator();

        district.setCity(cityBack);
        assertThat(district.getCity()).isEqualTo(cityBack);

        district.city(null);
        assertThat(district.getCity()).isNull();
    }
}
