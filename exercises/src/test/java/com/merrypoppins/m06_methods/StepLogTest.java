package com.merrypoppins.m06_methods;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StepLogTest {

    private static YourMethod logStep() {
        return YourMethod.find(StepLog.class, "logStep", void.class, String.class);
    }

    private static YourMethod stepLine() {
        return YourMethod.find(StepLog.class, "stepLine", String.class, int.class, String.class);
    }

    private static YourMethod logResult() {
        return YourMethod.find(StepLog.class, "logResult", void.class, String.class, boolean.class);
    }

    @Test
    void logStepPrintsTheStep() {
        assertEquals("STEP: Open the login screen", logStep().printed("Open the login screen"),
                "logStep(\"Open the login screen\") should PRINT this line");
    }

    @Test
    void logStepPrintsAnotherStep() {
        assertEquals("STEP: Tap Transfer", logStep().printed("Tap Transfer"),
                "logStep(\"Tap Transfer\") should PRINT this line");
    }

    @Test
    void stepLineHandsBackTheNumberedStep() {
        assertEquals("Step 2: Enter the PIN", stepLine().call(2, "Enter the PIN"),
                "stepLine(2, \"Enter the PIN\") should HAND BACK this text");
    }

    @Test
    void stepLineForAnotherStep() {
        assertEquals("Step 7: Confirm the transfer", stepLine().call(7, "Confirm the transfer"),
                "stepLine(7, \"Confirm the transfer\") should HAND BACK this text");
    }

    @Test
    void stepLinePrintsNothing() {
        assertEquals("", stepLine().printed(3, "Log out"),
                "stepLine should print nothing: it hands the text back, the caller decides what to do with it");
    }

    @Test
    void passedTestIsLoggedAsPass() {
        assertEquals("PASS: login", logResult().printed("login", true),
                "logResult(\"login\", true) should PRINT this line");
    }

    @Test
    void failedTestIsLoggedAsFail() {
        assertEquals("FAIL: transfer", logResult().printed("transfer", false),
                "logResult(\"transfer\", false) should PRINT this line");
    }
}
