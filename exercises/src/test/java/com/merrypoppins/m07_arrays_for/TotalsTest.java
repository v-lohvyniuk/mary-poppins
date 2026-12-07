package com.merrypoppins.m07_arrays_for;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(value = 2, unit = TimeUnit.SECONDS, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
class TotalsTest {

    @Test
    void totalOfThreePayments() {
        assertEquals(11550, Totals.totalCents(new int[] {1250, 400, 9900}),
                "totalCents({1250, 400, 9900}) should be 11550: 1250 + 400 + 9900");
    }

    @Test
    void totalOfFivePayments() {
        assertEquals(1500, Totals.totalCents(new int[] {100, 200, 300, 400, 500}),
                "totalCents({100, 200, 300, 400, 500}) should be 1500");
    }

    @Test
    void totalOfOnePayment() {
        assertEquals(5000, Totals.totalCents(new int[] {5000}),
                "totalCents({5000}) should be 5000: the first payment counts too");
    }

    @Test
    void totalOfAnEmptyStatementIsZero() {
        assertEquals(0, Totals.totalCents(new int[] {}),
                "totalCents({}) should be 0: no payments, nothing to add");
    }

    @Test
    void totalWithRefundsSubtractsThem() {
        assertEquals(800, Totals.totalCents(new int[] {1000, -300, 100}),
                "totalCents({1000, -300, 100}) should be 800: a refund (-300) makes the total smaller");
    }

    @Test
    void countsPaymentsMoreThanTheLimit() {
        assertEquals(2, Totals.countAbove(new int[] {100, 5000, 9000, 4000}, 4000),
                "countAbove({100, 5000, 9000, 4000}, limit 4000) should be 2: 5000 and 9000. Exactly 4000 is not MORE THAN 4000");
    }

    @Test
    void countsWithAnotherLimit() {
        assertEquals(3, Totals.countAbove(new int[] {600, 700, 800, 50}, 500),
                "countAbove({600, 700, 800, 50}, limit 500) should be 3: 600, 700 and 800");
    }

    @Test
    void theFirstPaymentIsCountedToo() {
        assertEquals(1, Totals.countAbove(new int[] {9000, 50}, 100),
                "countAbove({9000, 50}, limit 100) should be 1: the first payment, 9000, is more than 100");
    }

    @Test
    void theLastPaymentIsCountedToo() {
        assertEquals(1, Totals.countAbove(new int[] {50, 70, 9000}, 100),
                "countAbove({50, 70, 9000}, limit 100) should be 1: the last payment, 9000, is more than 100");
    }

    @Test
    void nothingAboveAHighLimit() {
        assertEquals(0, Totals.countAbove(new int[] {100, 200}, 50000),
                "countAbove({100, 200}, limit 50000) should be 0");
    }
}
