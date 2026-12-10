package com.alwifaq.agency.domain;

import static com.alwifaq.agency.domain.MediaTestSamples.*;
import static com.alwifaq.agency.domain.PropertyTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.alwifaq.agency.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MediaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Media.class);
        Media media1 = getMediaSample1();
        Media media2 = new Media();
        assertThat(media1).isNotEqualTo(media2);

        media2.setId(media1.getId());
        assertThat(media1).isEqualTo(media2);

        media2 = getMediaSample2();
        assertThat(media1).isNotEqualTo(media2);
    }

    @Test
    void propertyTest() {
        Media media = getMediaRandomSampleGenerator();
        Property propertyBack = getPropertyRandomSampleGenerator();

        media.setProperty(propertyBack);
        assertThat(media.getProperty()).isEqualTo(propertyBack);

        media.property(null);
        assertThat(media.getProperty()).isNull();
    }
}
