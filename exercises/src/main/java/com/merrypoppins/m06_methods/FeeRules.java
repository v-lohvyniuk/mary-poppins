package com.merrypoppins.m06_methods;

/**
 * Exercise 1: write whole methods yourself, header and all.
 *
 * Until now the method header (the first line) was always given. Now you write it.
 * Each comment below says the NAME, what goes IN (type and name) and what comes OUT (type).
 * The tests look for your method by exactly that name and those types, so check capitals and spelling.
 *
 * For now, every method starts with the word  static  (m10 explains why).
 */
public class FeeRules {

    // ---- An example that is already written. Read it, don't change it. ----
    //
    //   static   int          wholeEuros   (int cents)   {
    //   (magic)  what comes   the name     what goes in
    //            OUT
    //
    static int wholeEuros(int cents) {
        int euros = cents / 100;
        return euros;
    }

    /*
     * ATM fee: 2% of the amount you take out.
     *
     *   Name:        atmFeeCents
     *   In:          amountCents (an int)
     *   Out:         an int, the fee in cents
     *   Examples:    10000 -> 200,   2550 -> 51
     */
    static int atmFeeCents (int amountCents){
        int atmFee = amountCents * 2 / 100;
        return atmFee;
    }

    /*
     * A transfer is "large" when the amount is MORE THAN 100000 cents (1000.00).
     * Exactly 100000 is not large yet.
     *
     *   Name:        isLargeTransfer
     *   In:          amountCents (an int)
     *   Out:         a boolean
     *   Examples:    150000 -> true,   100000 -> false
     */
    static boolean isLargeTransfer (int amountCents){
        boolean isLarge = amountCents > 100000;
        return isLarge;
    }


    /*
     * On the receipt, a card number is hidden except its last four digits.
     * Put four stars and a space in front of them.
     *
     *   Name:        maskedCard
     *   In:          lastFour (a String)
     *   Out:         a String
     *   Example:     "1234" -> "**** 1234"
     */
    static String maskedCard (String lastFour){
        String masked = "**** " + lastFour;
        return masked;
    }
}
