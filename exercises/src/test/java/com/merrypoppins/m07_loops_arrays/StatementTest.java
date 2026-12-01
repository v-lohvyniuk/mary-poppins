package com.merrypoppins.m07_loops_arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(value = 2, unit = TimeUnit.SECONDS, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
class StatementTest {

    @Test
    void firstPaymentIsAtIndexZero() {
        assertEquals(1250, Statement.firstPayment(new int[] {1250, 400, 9900}),
                "firstPayment({1250, 400, 9900}) should be 1250: the first box is number 0");
    }

    @Test
    void firstPaymentOfAnotherStatement() {
        assertEquals(700, Statement.firstPayment(new int[] {700, 25}),
                "firstPayment({700, 25}) should be 700");
    }

    @Test
    void lastPaymentOfThreePayments() {
        assertEquals(9900, Statement.lastPayment(new int[] {1250, 400, 9900}),
                "lastPayment({1250, 400, 9900}) should be 9900");
    }

    @Test
    void lastPaymentOfTwoPayments() {
        assertEquals(25, Statement.lastPayment(new int[] {700, 25}),
                "lastPayment({700, 25}) should be 25: it must work for any length, not only 3");
    }

    @Test
    void firstAndLastAreTheSameForOnePayment() {
        assertEquals(5000, Statement.lastPayment(new int[] {5000}),
                "lastPayment({5000}) should be 5000: with one payment, the first is also the last");
    }

    @Test
    void countOfThreePayments() {
        assertEquals(3, Statement.paymentCount(new int[] {1250, 400, 9900}),
                "paymentCount({1250, 400, 9900}) should be 3");
    }

    @Test
    void countOfTwoPayments() {
        assertEquals(2, Statement.paymentCount(new int[] {700, 25}),
                "paymentCount({700, 25}) should be 2");
    }
}
