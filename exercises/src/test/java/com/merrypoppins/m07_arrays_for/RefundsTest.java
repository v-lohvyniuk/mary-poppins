package com.merrypoppins.m07_arrays_for;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(value = 2, unit = TimeUnit.SECONDS, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
class RefundsTest {

    @Test
    void countsTwoRefundsOfFour() {
        assertEquals(2, Totals.countRefunds(new int[] {1250, -400, 9900, -50}),
                "countRefunds({1250, -400, 9900, -50}) should be 2: -400 and -50");
    }

    @Test
    void theFirstPaymentCanBeARefund() {
        assertEquals(1, Totals.countRefunds(new int[] {-700, 25}),
                "countRefunds({-700, 25}) should be 1: the first payment, -700, is a refund");
    }

    @Test
    void noRefunds() {
        assertEquals(0, Totals.countRefunds(new int[] {1250, 400}),
                "countRefunds({1250, 400}) should be 0: nothing below 0");
    }

    @Test
    void emptyStatementHasNoRefunds() {
        assertEquals(0, Totals.countRefunds(new int[] {}),
                "countRefunds({}) should be 0: no payments, no refunds");
    }
}
