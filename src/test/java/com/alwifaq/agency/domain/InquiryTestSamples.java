package com.alwifaq.agency.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class InquiryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Inquiry getInquirySample1() {
        return new Inquiry().id(1L);
    }

    public static Inquiry getInquirySample2() {
        return new Inquiry().id(2L);
    }

    public static Inquiry getInquiryRandomSampleGenerator() {
        return new Inquiry().id(longCount.incrementAndGet());
    }
}
