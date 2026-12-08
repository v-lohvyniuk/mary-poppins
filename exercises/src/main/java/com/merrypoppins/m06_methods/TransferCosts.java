package com.merrypoppins.m06_methods;

/**
 * Exercise 2: methods that CALL other methods.
 *
 * Write the fee rule once, in feeCents. The other two methods must USE feeCents
 * instead of repeating the rule (like a test case that says "precondition: do step Login"
 * instead of copying all the Login steps again).
 *
 * All amounts are in cents.
 */
public class TransferCosts {

    /*
     * The transfer fee is 1% of the amount, but never less than 50 cents.
     *
     *   Name:        feeCents
     *   In:          amountCents (an int)
     *   Out:         an int, the fee in cents
     *   Examples:    10000 -> 100,   2000 -> 50 (1% would be only 20, so the minimum 50 is used)
     */
    static int feeCents (int amountCents){
        int fee = amountCents / 100; 
        if (fee > 50){
            return fee;
        } else {
            return 50;
        }
    }


    /*
     * What the customer pays in total: the amount plus its fee.
     * Use feeCents. Don't write the 1% rule again.
     *
     *   Name:        totalCostCents
     *   In:          amountCents (an int)
     *   Out:         an int
     *   Example:     10000 -> 10100
     */
    static int totalCostCents (int amountCents){
        return feeCents(amountCents) + amountCents;
    }


    /*
     * Can the customer afford this transfer? Only if the balance covers the amount AND its fee.
     * Exactly enough is enough.
     *
     *   Name:        canAfford
     *   In:          balanceCents (an int), then amountCents (an int), in THIS order
     *   Out:         a boolean
     *   Examples:    balance 10100, amount 10000 -> true
     *                balance 10000, amount 10000 -> false (the fee doesn't fit)
     */
    static boolean canAfford (int balanceCents, int amountCents){
        boolean afford = balanceCents >= totalCostCents(amountCents);
        return afford;
    }
    

}
