package com.merrypoppins.m08_loops_scope;

/**
 * Exercise 3: where you create a box matters (scope).
 *
 * The arrays here are balance changes in cents: money in is positive, money out is negative.
 * Every array in this exercise has at least one value.
 */
public class LargestPayment {

    /**
     * The largest value in the array. Careful: ALL the values can be negative.
     *
     *   amounts               | result
     *   ----------------------+-------
     *   {1250, 9900, 400}     | 9900
     *   {-500, -1200, -50}    | -50
     */
    static int largestCents(int[] amounts) {
        // TODO
        return 0;
    }

    /**
     * The index (position, starting at 0) of the FIRST value that is MORE THAN the limit.
     * If no value is more than the limit, hand back -1 (that means "not found").
     *
     *   amounts               | limitCents | result
     *   ----------------------+------------+-------
     *   {100, 5000, 9000}     | 4000       | 1
     *   {4000, 100, 4001}     | 4000       | 2      (exactly 4000 is not MORE THAN)
     *   {100, 200}            | 4000       | -1
     */
    static int firstIndexAbove(int[] amounts, int limitCents) {
        // TODO
        return 0;
    }
}
