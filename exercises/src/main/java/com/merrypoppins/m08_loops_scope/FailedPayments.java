package com.merrypoppins.m08_loops_scope;

/**
 * Exercise 1 and 2: a for-each loop and while loops.
 */
public class FailedPayments {

    /*
     * How many payments failed? Count the statuses that are exactly "FAILED".
     * The statuses come from the payments API.
     *
     *   statuses                          | result
     *   ----------------------------------+-------
     *   {"OK", "FAILED", "OK", "FAILED"}  | 2
     *   {"failed", "FAILED", "FAILED_RETRY"} | 1   (only exactly FAILED counts)
     *   {}                                | 0
     *
     * You write this whole method yourself, like in m06:
     *
     *   Name:        countFailed
     *   In:          statuses (a String[])
     *   Out:         an int
     */
    // TODO: write the method countFailed here


    /**
     * A savings goal: every month the customer adds the same amount.
     * How many months until the savings reach the goal (at least the goal)?
     * monthlyCents is always more than 0.
     *
     *   savedCents | monthlyCents | goalCents | result
     *   -----------+--------------+-----------+-------
     *   0          | 10000        | 30000     | 3
     *   0          | 10000        | 25000     | 3      (after 2 months it's 20000: not enough yet)
     *   30000      | 10000        | 30000     | 0      (already reached)
     */
    static int monthsToGoal(int savedCents, int monthlyCents, int goalCents) {
        // TODO: use a while loop
        return 0;
    }

    /**
     * Exercise 2: this method is ALREADY WRITTEN, by a colleague. It has ONE bug.
     * Don't rewrite it: run the tests, read what they say, find the place, fix only that.
     *
     * A payment is retried until the bank answers "OK", at most 3 attempts.
     * results = the bank's answer for each attempt (always at least 3 answers).
     * How many attempts were used?
     *
     *   results                              | result
     *   -------------------------------------+-------
     *   {"OK", "FAILED", "FAILED"}           | 1
     *   {"FAILED", "OK", "FAILED"}           | 2
     *   {"FAILED", "FAILED", "OK"}           | 3
     *   {"FAILED", "FAILED", "FAILED"}       | 3      (gave up after 3)
     */
    static int attemptsUsed(String[] results) {
        int attempt = 0;
        boolean ok = false;
        while (!ok && attempt < 3) {
            ok = results[attempt].equals("OK");
        }
        return attempt;
    }
}
