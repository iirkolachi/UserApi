package listeners;

import database.ResultLogger;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestResultListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        result.setAttribute("startTime", System.currentTimeMillis());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log(result, "PASSED");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log(result, "FAILED");
    }

    private void log(ITestResult result, String status) {
        long duration = result.getEndMillis() - result.getStartMillis();
        ResultLogger.saveResult(
                result.getMethod().getMethodName(),
                status,
                duration
        );
    }
}
