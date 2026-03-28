package Utils;

import java.io.IOException;

import org.testng.*;

import com.aventstack.extentreports.*;

import saucV456.BaseClass;

public class ExtentListner implements ITestListener {

    ExtentReports extent = ExtentManager.getExtent();
    ExtentTest test;
    
    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());

        for (String group : result.getMethod().getGroups()) {
            test.assignCategory(group);
        }
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.log(Status.FAIL, result.getThrowable());

        String screenshot =
		        BaseClass.captureScreenshot(result.getMethod().getMethodName());
		test.addScreenCaptureFromPath(screenshot);
    }
    
    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}

