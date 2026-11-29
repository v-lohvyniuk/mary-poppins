package com.merrypoppins.m06_methods;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TransferCostsTest {

    private static YourMethod feeCents() {
        return YourMethod.find(TransferCosts.class, "feeCents", int.class, int.class);
    }

    private static YourMethod totalCostCents() {
        return YourMethod.find(TransferCosts.class, "totalCostCents", int.class, int.class);
    }

    private static YourMethod canAfford() {
        return YourMethod.find(TransferCosts.class, "canAfford", boolean.class, int.class, int.class);
    }

    @Test
    void feeIsOnePercent() {
        assertEquals(100, feeCents().call(10000),
                "feeCents(10000) should be 100: 1% of 10000");
    }

    @Test
    void feeForAnotherAmountIsOnePercent() {
        assertEquals(75, feeCents().call(7500),
                "feeCents(7500) should be 75: 1% of 7500");
    }

    @Test
    void smallTransferPaysTheMinimumFee() {
        assertEquals(50, feeCents().call(2000),
                "feeCents(2000) should be 50: 1% is only 20, and the fee is never less than 50");
    }

    @Test
    void feeOfExactlyTheMinimum() {
        assertEquals(50, feeCents().call(5000),
                "feeCents(5000) should be 50: 1% is exactly 50");
    }

    @Test
    void totalIsTheAmountPlusItsFee() {
        assertEquals(10100, totalCostCents().call(10000),
                "totalCostCents(10000) should be 10100: amount 10000 + fee 100");
    }

    @Test
    void totalOfASmallTransferIncludesTheMinimumFee() {
        assertEquals(2050, totalCostCents().call(2000),
                "totalCostCents(2000) should be 2050: amount 2000 + the minimum fee 50");
    }

    @Test
    void canAffordWithExactlyEnough() {
        assertEquals(true, canAfford().call(10100, 10000),
                "canAfford(balance 10100, amount 10000) should be true: 10100 covers 10000 + fee 100 exactly");
    }

    @Test
    void cannotAffordWhenOneCentShort() {
        assertEquals(false, canAfford().call(10099, 10000),
                "canAfford(balance 10099, amount 10000) should be false: the total cost is 10100");
    }

    @Test
    void cannotAffordWhenTheFeeDoesNotFit() {
        assertEquals(false, canAfford().call(2000, 2000),
                "canAfford(balance 2000, amount 2000) should be false: the amount fits, but amount + fee is 2050");
    }

    @Test
    void richCustomerCanAffordASmallTransfer() {
        assertEquals(true, canAfford().call(100000, 1000),
                "canAfford(balance 100000, amount 1000) should be true: a big balance easily covers 1000 + fee 50");
    }
}
