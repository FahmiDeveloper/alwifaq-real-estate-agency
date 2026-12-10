package com.alwifaq.agency.domain;

import static com.alwifaq.agency.domain.ClientTestSamples.*;
import static com.alwifaq.agency.domain.InquiryTestSamples.*;
import static com.alwifaq.agency.domain.PropertyTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.alwifaq.agency.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class InquiryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Inquiry.class);
        Inquiry inquiry1 = getInquirySample1();
        Inquiry inquiry2 = new Inquiry();
        assertThat(inquiry1).isNotEqualTo(inquiry2);

        inquiry2.setId(inquiry1.getId());
        assertThat(inquiry1).isEqualTo(inquiry2);

        inquiry2 = getInquirySample2();
        assertThat(inquiry1).isNotEqualTo(inquiry2);
    }

    @Test
    void clientTest() {
        Inquiry inquiry = getInquiryRandomSampleGenerator();
        Client clientBack = getClientRandomSampleGenerator();

        inquiry.setClient(clientBack);
        assertThat(inquiry.getClient()).isEqualTo(clientBack);

        inquiry.client(null);
        assertThat(inquiry.getClient()).isNull();
    }

    @Test
    void propertyTest() {
        Inquiry inquiry = getInquiryRandomSampleGenerator();
        Property propertyBack = getPropertyRandomSampleGenerator();

        inquiry.setProperty(propertyBack);
        assertThat(inquiry.getProperty()).isEqualTo(propertyBack);

        inquiry.property(null);
        assertThat(inquiry.getProperty()).isNull();
    }
}
