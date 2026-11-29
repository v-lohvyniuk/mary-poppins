package com.merrypoppins.m06_methods;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FeeRulesTest {

    private static YourMethod atmFeeCents() {
        return YourMethod.find(FeeRules.class, "atmFeeCents", int.class, int.class);
    }

    private static YourMethod isLargeTransfer() {
        return YourMethod.find(FeeRules.class, "isLargeTransfer", boolean.class, int.class);
    }

    private static YourMethod maskedCard() {
        return YourMethod.find(FeeRules.class, "maskedCard", String.class, String.class);
    }

    @Test
    void atmFeeIsTwoPercent() {
        assertEquals(200, atmFeeCents().call(10000),
                "atmFeeCents(10000) should be 200: 2% of 10000");
    }

    @Test
    void atmFeeForAnUnevenAmount() {
        assertEquals(51, atmFeeCents().call(2550),
                "atmFeeCents(2550) should be 51: 2550 * 2 / 100 (multiply first, then divide)");
    }

    @Test
    void transferOverTheLimitIsLarge() {
        assertEquals(true, isLargeTransfer().call(150000),
                "isLargeTransfer(150000) should be true: more than 100000");
    }

    @Test
    void transferOfExactlyTheLimitIsNotLargeYet() {
        assertEquals(false, isLargeTransfer().call(100000),
                "isLargeTransfer(100000) should be false: exactly 100000 is not MORE THAN 100000");
    }

    @Test
    void transferOneCentOverTheLimitIsLarge() {
        assertEquals(true, isLargeTransfer().call(100001),
                "isLargeTransfer(100001) should be true: one cent more than 100000");
    }

    @Test
    void smallTransferIsNotLarge() {
        assertEquals(false, isLargeTransfer().call(2500),
                "isLargeTransfer(2500) should be false");
    }

    @Test
    void cardIsMaskedExceptTheLastFour() {
        assertEquals("**** 1234", maskedCard().call("1234"),
                "maskedCard(\"1234\") should be four stars, a space, then 1234");
    }

    @Test
    void anotherCardIsMaskedWithItsOwnDigits() {
        assertEquals("**** 0042", maskedCard().call("0042"),
                "maskedCard(\"0042\") should show the digits it was given: 0042");
    }
}
