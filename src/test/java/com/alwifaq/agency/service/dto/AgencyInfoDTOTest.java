package com.alwifaq.agency.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.alwifaq.agency.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AgencyInfoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AgencyInfoDTO.class);
        AgencyInfoDTO agencyInfoDTO1 = new AgencyInfoDTO();
        agencyInfoDTO1.setId(1L);
        AgencyInfoDTO agencyInfoDTO2 = new AgencyInfoDTO();
        assertThat(agencyInfoDTO1).isNotEqualTo(agencyInfoDTO2);
        agencyInfoDTO2.setId(agencyInfoDTO1.getId());
        assertThat(agencyInfoDTO1).isEqualTo(agencyInfoDTO2);
        agencyInfoDTO2.setId(2L);
        assertThat(agencyInfoDTO1).isNotEqualTo(agencyInfoDTO2);
        agencyInfoDTO1.setId(null);
        assertThat(agencyInfoDTO1).isNotEqualTo(agencyInfoDTO2);
    }
}
