package com.alwifaq.agency.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AmenityTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Amenity getAmenitySample1() {
        return new Amenity().id(1L).label("label1");
    }

    public static Amenity getAmenitySample2() {
        return new Amenity().id(2L).label("label2");
    }

    public static Amenity getAmenityRandomSampleGenerator() {
        return new Amenity().id(longCount.incrementAndGet()).label(UUID.randomUUID().toString());
    }
}
