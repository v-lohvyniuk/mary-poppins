package com.merrypoppins.m07_loops_arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(value = 2, unit = TimeUnit.SECONDS, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
class FailedPaymentsTest {

    /** Makes fresh copies of the texts, the way text parsed from a real API response is (like m04's fromApi). */
    private static String[] fromApi(String... statuses) {
        String[] copies = new String[statuses.length];
        for (int i = 0; i < statuses.length; i++) {
            copies[i] = new String(statuses[i]);
        }
        return copies;
    }

    private static Object countFailed(String[] statuses) {
        return YourMethod.find(FailedPayments.class, "countFailed", int.class, String[].class)
                .call((Object) statuses);
    }

    @Test
    void countsTheFailedStatuses() {
        assertEquals(2, countFailed(fromApi("OK", "FAILED", "OK", "FAILED")),
                "countFailed({OK, FAILED, OK, FAILED}) from the API should be 2");
    }

    @Test
    void countsThreeFailedInARow() {
        assertEquals(3, countFailed(fromApi("FAILED", "FAILED", "FAILED", "PENDING")),
                "countFailed({FAILED, FAILED, FAILED, PENDING}) from the API should be 3");
    }

    @Test
    void noFailedStatuses() {
        assertEquals(0, countFailed(fromApi("OK", "PENDING", "OK")),
                "countFailed({OK, PENDING, OK}) should be 0");
    }

    @Test
    void emptyListHasNoFailures() {
        assertEquals(0, countFailed(fromApi()),
                "countFailed({}) should be 0: no payments, no failures");
    }

    @Test
    void onlyExactlyFailedCounts() {
        assertEquals(1, countFailed(fromApi("failed", "FAILED", "FAILED_RETRY")),
                "countFailed({failed, FAILED, FAILED_RETRY}) should be 1: only exactly FAILED counts, other spellings are other statuses");
    }

    @Test
    void threeMonthsFromZero() {
        assertEquals(3, FailedPayments.monthsToGoal(0, 10000, 30000),
                "monthsToGoal(saved 0, monthly 10000, goal 30000) should be 3: 10000, 20000, 30000 reaches the goal");
    }

    @Test
    void lastMonthGoesOverTheGoal() {
        assertEquals(3, FailedPayments.monthsToGoal(0, 10000, 25000),
                "monthsToGoal(saved 0, monthly 10000, goal 25000) should be 3: after 2 months it's 20000, not enough yet");
    }

    @Test
    void startsFromWhatIsAlreadySaved() {
        assertEquals(2, FailedPayments.monthsToGoal(15000, 10000, 30000),
                "monthsToGoal(saved 15000, monthly 10000, goal 30000) should be 2: 25000, then 35000");
    }

    @Test
    void goalAlreadyReached() {
        assertEquals(0, FailedPayments.monthsToGoal(30000, 10000, 30000),
                "monthsToGoal(saved 30000, monthly 10000, goal 30000) should be 0: the goal is already reached");
    }
}
