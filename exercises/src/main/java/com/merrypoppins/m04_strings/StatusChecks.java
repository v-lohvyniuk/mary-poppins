package com.merrypoppins.m04_strings;

/**
 * Exercise 3: comparing text that comes back from the bank's API.
 *
 * In real tests, statuses and currencies arrive from an API response, not from your own code.
 * The tests here do the same, so compare text the right way.
 */
public class StatusChecks {

    /** Is the status exactly "APPROVED"? */
    static boolean isApproved(String status) {
        boolean statuses = status.equals("APPROVED");
        return statuses;
    }

    /** A status is final if it is "APPROVED" or "DECLINED" (anything else, like "PENDING", can still change). */
    static boolean isFinal(String status) {
        boolean statusFinal = status.equals("APPROVED") || status.equals("DECLINED");
        return statusFinal;
    }

    /** Are the two currency codes the same, ignoring capitals? Example: ("eur", "EUR") -> true */
    static boolean isSameCurrency(String first, String second) {
        boolean currency = first.equalsIgnoreCase(second);
        return currency;
    }
}
