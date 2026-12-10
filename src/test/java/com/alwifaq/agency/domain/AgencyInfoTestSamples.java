package com.alwifaq.agency.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AgencyInfoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AgencyInfo getAgencyInfoSample1() {
        return new AgencyInfo()
            .id(1L)
            .name("name1")
            .logoUrl("logoUrl1")
            .headerPhotoUrl("headerPhotoUrl1")
            .phone("phone1")
            .whatsappNumber("whatsappNumber1")
            .address("address1");
    }

    public static AgencyInfo getAgencyInfoSample2() {
        return new AgencyInfo()
            .id(2L)
            .name("name2")
            .logoUrl("logoUrl2")
            .headerPhotoUrl("headerPhotoUrl2")
            .phone("phone2")
            .whatsappNumber("whatsappNumber2")
            .address("address2");
    }

    public static AgencyInfo getAgencyInfoRandomSampleGenerator() {
        return new AgencyInfo()
            .id(longCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .logoUrl(UUID.randomUUID().toString())
            .headerPhotoUrl(UUID.randomUUID().toString())
            .phone(UUID.randomUUID().toString())
            .whatsappNumber(UUID.randomUUID().toString())
            .address(UUID.randomUUID().toString());
    }
}
