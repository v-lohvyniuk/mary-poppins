package com.merrypoppins.m08_loops_scope;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(value = 2, unit = TimeUnit.SECONDS, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
class RetryTest {

    @Test
    void okOnTheFirstAttempt() {
        assertEquals(1, FailedPayments.attemptsUsed(new String[] {"OK", "FAILED", "FAILED"}),
                "attemptsUsed({OK, FAILED, FAILED}) should be 1: the first attempt worked, and that attempt counts");
    }

    @Test
    void okOnTheSecondAttempt() {
        assertEquals(2, FailedPayments.attemptsUsed(new String[] {"FAILED", "OK", "FAILED"}),
                "attemptsUsed({FAILED, OK, FAILED}) should be 2");
    }

    @Test
    void okOnTheThirdAttempt() {
        assertEquals(3, FailedPayments.attemptsUsed(new String[] {"FAILED", "FAILED", "OK"}),
                "attemptsUsed({FAILED, FAILED, OK}) should be 3");
    }

    @Test
    void givesUpAfterThreeAttempts() {
        assertEquals(3, FailedPayments.attemptsUsed(new String[] {"FAILED", "FAILED", "FAILED", "OK"}),
                "attemptsUsed({FAILED, FAILED, FAILED, OK}) should be 3: at most 3 attempts, the 4th answer is never asked for");
    }
}
