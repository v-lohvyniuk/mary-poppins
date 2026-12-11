package com.merrypoppins.m07_arrays_for;

/**
 * Exercise 2 and 3: go through EVERY payment with a classic for loop.
 *
 * All amounts are in cents. An array here can also be empty: {}.
 */
public class Totals {

    /**
     * The sum of all payments. An empty statement has a total of 0.
     *
     *   amounts                   | result
     *   --------------------------+-------
     *   {1250, 400, 9900}         | 11550
     *   {5000}                    | 5000
     *   {}                        | 0
     */
    static int totalCents(int[] amounts) {
        int result = 0;
        for (int i = 0; i < amounts.length; i++) {
           result = result + amounts[i]; 
        }
        return result;
    }

    /**
     * How many payments are MORE THAN the limit? A payment of exactly the limit doesn't count.
     *
     *   amounts                   | limitCents | result
     *   --------------------------+------------+-------
     *   {100, 5000, 9000, 4000}   | 4000       | 2       (exactly 4000 doesn't count)
     *   {100, 200}                | 50000      | 0
     */
    static int countAbove(int[] amounts, int limitCents) {
        int count = 0;
        for (int i = 0; i < amounts.length; i++) {
            if (amounts[i] > limitCents){
                count++;
            }   
        }
        return count;
    }

    /**
     * Exercise 3: this method is ALREADY WRITTEN, by a colleague. It has ONE bug.
     * Don't rewrite it: run the tests, read what they say, find the line, fix only that.
     *
     * How many refunds are on the statement? A refund is money back, so its amount is below 0.
     *
     *   amounts                   | result
     *   --------------------------+-------
     *   {1250, -400, 9900, -50}   | 2
     *   {-700, 25}                | 1
     *   {1250, 400}               | 0
     *   {}                        | 0
     */
    static int countRefunds(int[] amounts) {
        int refunds = 0;
        for (int i = 0; i < amounts.length; i++) {
            if (amounts[i] < 0) {
                refunds = refunds + 1;
            }
        }
        return refunds;
    }
}
