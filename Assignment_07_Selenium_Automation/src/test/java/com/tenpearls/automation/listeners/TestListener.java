package com.tenpearls.automation.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG ITestListener providing structured console execution reporting
 * across test suites and individual test cases.
 */
public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("======================================================================");
        System.out.println("[SUITE START] " + context.getName());
        System.out.println("======================================================================");
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("[TEST START]  " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        long durationMs = result.getEndMillis() - result.getStartMillis();
        System.out.println("[TEST PASS]   " + result.getMethod().getMethodName() + " (" + durationMs + " ms)");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.err.println("[TEST FAIL]   " + result.getMethod().getMethodName()
                + " -> " + result.getThrowable().getMessage());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("[TEST SKIP]   " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("[SUITE DONE]  %s | Passed: %d | Failed: %d | Skipped: %d%n",
                context.getName(),
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
        System.out.println("----------------------------------------------------------------------");
    }
}
