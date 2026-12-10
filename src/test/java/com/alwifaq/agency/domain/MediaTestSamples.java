package com.alwifaq.agency.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class MediaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Media getMediaSample1() {
        return new Media().id(1L).url("url1").thumbnailUrl("thumbnailUrl1").displayOrder(1).durationSeconds(1).sizeBytes(1L);
    }

    public static Media getMediaSample2() {
        return new Media().id(2L).url("url2").thumbnailUrl("thumbnailUrl2").displayOrder(2).durationSeconds(2).sizeBytes(2L);
    }

    public static Media getMediaRandomSampleGenerator() {
        return new Media()
            .id(longCount.incrementAndGet())
            .url(UUID.randomUUID().toString())
            .thumbnailUrl(UUID.randomUUID().toString())
            .displayOrder(intCount.incrementAndGet())
            .durationSeconds(intCount.incrementAndGet())
            .sizeBytes(longCount.incrementAndGet());
    }
}
