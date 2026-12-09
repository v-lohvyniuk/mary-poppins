package com.merrypoppins.m07_arrays_for;

/**
 * Exercise 1: a bank statement as an array of payments.
 *
 * An int[] is a numbered list of ints. The numbers (indexes) start at 0.
 * Every array in this exercise has at least one payment. All amounts are in cents.
 */
public class Statement {

    /**
     * The first payment on the statement.
     *
     *   amounts              | result
     *   ---------------------+-------
     *   {1250, 400, 9900}    | 1250
     *   {700, 25}            | 700
     */
    static int firstPayment(int[] amounts) {
        int first = amounts[0];
        return first;
    }

    /**
     * The last payment on the statement. It must work for a statement of ANY length.
     *
     *   amounts              | result
     *   ---------------------+-------
     *   {1250, 400, 9900}    | 9900
     *   {700, 25}            | 25
     *   {5000}               | 5000
     */
    static int lastPayment(int[] amounts) {
        int last = amounts[amounts.length - 1];
        return last;
    }

    /**
     * How many payments are on the statement.
     *
     *   amounts              | result
     *   ---------------------+-------
     *   {1250, 400, 9900}    | 3
     *   {700, 25}            | 2
     */
    static int paymentCount(int[] amounts) {
        int count = amounts.length;
        return count;
    }
}
