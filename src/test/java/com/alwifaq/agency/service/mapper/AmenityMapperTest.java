package com.alwifaq.agency.service.mapper;

import static com.alwifaq.agency.domain.AmenityAsserts.*;
import static com.alwifaq.agency.domain.AmenityTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AmenityMapperTest {

    private AmenityMapper amenityMapper;

    @BeforeEach
    void setUp() {
        amenityMapper = new AmenityMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAmenitySample1();
        var actual = amenityMapper.toEntity(amenityMapper.toDto(expected));
        assertAmenityAllPropertiesEquals(expected, actual);
    }
}
