package com.alwifaq.agency.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class PropertyTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Property getPropertySample1() {
        return new Property().id(1L).reference("reference1").title("title1").bedroomCount(1).address("address1").viewCount(1);
    }

    public static Property getPropertySample2() {
        return new Property().id(2L).reference("reference2").title("title2").bedroomCount(2).address("address2").viewCount(2);
    }

    public static Property getPropertyRandomSampleGenerator() {
        return new Property()
            .id(longCount.incrementAndGet())
            .reference(UUID.randomUUID().toString())
            .title(UUID.randomUUID().toString())
            .bedroomCount(intCount.incrementAndGet())
            .address(UUID.randomUUID().toString())
            .viewCount(intCount.incrementAndGet());
    }
}
