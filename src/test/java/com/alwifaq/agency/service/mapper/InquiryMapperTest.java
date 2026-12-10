package com.alwifaq.agency.service.mapper;

import static com.alwifaq.agency.domain.InquiryAsserts.*;
import static com.alwifaq.agency.domain.InquiryTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InquiryMapperTest {

    private InquiryMapper inquiryMapper;

    @BeforeEach
    void setUp() {
        inquiryMapper = new InquiryMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getInquirySample1();
        var actual = inquiryMapper.toEntity(inquiryMapper.toDto(expected));
        assertInquiryAllPropertiesEquals(expected, actual);
    }
}
