package com.merrypoppins.m06_methods;

/**
 * Exercise 3: a tiny test log. Some methods PRINT a line (they hand nothing back),
 * one HANDS BACK a line (it prints nothing).
 *
 * Read "Out" carefully for each method: it tells you which kind it is.
 */
public class StepLog {

    /*
     * Print one step of a test, so a person can read it in the console.
     *
     *   Name:        logStep
     *   In:          step (a String)
     *   Out:         nothing (void). It PRINTS one line.
     *   Example:     "Open the login screen"  prints   STEP: Open the login screen
     */
    static void logStep(String step){
        System.out.println("STEP: " + step);
    }


    /*
     * Build the text of a numbered step for a test report. Don't print it: hand it back.
     *
     *   Name:        stepLine
     *   In:          number (an int), then step (a String)
     *   Out:         a String
     *   Example:     2, "Enter the PIN"  ->  "Step 2: Enter the PIN"
     */
    static String stepLine(int number, String step){
        return "Step " + number + ": " + step;
    }


    /*
     * Print the result of one test.
     *
     *   Name:        logResult
     *   In:          testName (a String), then passed (a boolean)
     *   Out:         nothing (void). It PRINTS one line.
     *   Examples:    "login", true      prints   PASS: login
     *                "transfer", false  prints   FAIL: transfer
     */
    static void logResult(String testName, boolean passed){
        if (passed){
            System.out.println("PASS: " + testName);
        } else {
            System.out.println("FAIL: " + testName);
        }
    }

}
