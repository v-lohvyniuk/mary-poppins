package com.merrypoppins.m07_loops_arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(value = 2, unit = TimeUnit.SECONDS, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
class LargestPaymentTest {

    @Test
    void largestInTheMiddle() {
        assertEquals(9900, LargestPayment.largestCents(new int[] {1250, 9900, 400}),
                "largestCents({1250, 9900, 400}) should be 9900");
    }

    @Test
    void largestIsTheFirst() {
        assertEquals(7000, LargestPayment.largestCents(new int[] {7000, 300, 650}),
                "largestCents({7000, 300, 650}) should be 7000: the first value can be the largest");
    }

    @Test
    void largestIsTheLast() {
        assertEquals(50000, LargestPayment.largestCents(new int[] {200, 300, 50000}),
                "largestCents({200, 300, 50000}) should be 50000: the last value can be the largest");
    }

    @Test
    void largestWhenAllAreNegative() {
        assertEquals(-50, LargestPayment.largestCents(new int[] {-500, -1200, -50}),
                "largestCents({-500, -1200, -50}) should be -50: all money out, and -50 is the largest. 0 is not in the array");
    }

    @Test
    void firstIndexAboveTheLimit() {
        assertEquals(1, LargestPayment.firstIndexAbove(new int[] {100, 5000, 9000}, 4000),
                "firstIndexAbove({100, 5000, 9000}, limit 4000) should be 1: 5000 is at index 1 (counting from 0), and it's the FIRST one");
    }

    @Test
    void firstIndexCanBeZero() {
        assertEquals(0, LargestPayment.firstIndexAbove(new int[] {9000, 100}, 4000),
                "firstIndexAbove({9000, 100}, limit 4000) should be 0: the very first value is more than 4000");
    }

    @Test
    void exactlyTheLimitIsNotAbove() {
        assertEquals(2, LargestPayment.firstIndexAbove(new int[] {4000, 100, 4001}, 4000),
                "firstIndexAbove({4000, 100, 4001}, limit 4000) should be 2: exactly 4000 is not MORE THAN 4000");
    }

    @Test
    void minusOneWhenNothingIsAbove() {
        assertEquals(-1, LargestPayment.firstIndexAbove(new int[] {100, 200}, 4000),
                "firstIndexAbove({100, 200}, limit 4000) should be -1: nothing is more than 4000");
    }
}
