package com.alwifaq.agency.domain;

import static com.alwifaq.agency.domain.AgencyInfoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.alwifaq.agency.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AgencyInfoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AgencyInfo.class);
        AgencyInfo agencyInfo1 = getAgencyInfoSample1();
        AgencyInfo agencyInfo2 = new AgencyInfo();
        assertThat(agencyInfo1).isNotEqualTo(agencyInfo2);

        agencyInfo2.setId(agencyInfo1.getId());
        assertThat(agencyInfo1).isEqualTo(agencyInfo2);

        agencyInfo2 = getAgencyInfoSample2();
        assertThat(agencyInfo1).isNotEqualTo(agencyInfo2);
    }
}
