package com.alwifaq.agency.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.alwifaq.agency.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class InquiryDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(InquiryDTO.class);
        InquiryDTO inquiryDTO1 = new InquiryDTO();
        inquiryDTO1.setId(1L);
        InquiryDTO inquiryDTO2 = new InquiryDTO();
        assertThat(inquiryDTO1).isNotEqualTo(inquiryDTO2);
        inquiryDTO2.setId(inquiryDTO1.getId());
        assertThat(inquiryDTO1).isEqualTo(inquiryDTO2);
        inquiryDTO2.setId(2L);
        assertThat(inquiryDTO1).isNotEqualTo(inquiryDTO2);
        inquiryDTO1.setId(null);
        assertThat(inquiryDTO1).isNotEqualTo(inquiryDTO2);
    }
}
