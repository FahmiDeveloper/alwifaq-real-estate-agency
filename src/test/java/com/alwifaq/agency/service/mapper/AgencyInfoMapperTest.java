package com.alwifaq.agency.service.mapper;

import static com.alwifaq.agency.domain.AgencyInfoAsserts.*;
import static com.alwifaq.agency.domain.AgencyInfoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AgencyInfoMapperTest {

    private AgencyInfoMapper agencyInfoMapper;

    @BeforeEach
    void setUp() {
        agencyInfoMapper = new AgencyInfoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAgencyInfoSample1();
        var actual = agencyInfoMapper.toEntity(agencyInfoMapper.toDto(expected));
        assertAgencyInfoAllPropertiesEquals(expected, actual);
    }
}
