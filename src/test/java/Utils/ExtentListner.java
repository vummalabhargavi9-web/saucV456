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
   
		try {
		String	screenshot = BaseClass.captureScreenshot(result.getMethod().getMethodName());
			if(screenshot != null) {
				test.addScreenCaptureFromPath(screenshot);
			}
		} catch (IOException e) {
			e.printStackTrace();
		
		test.log(Status.WARNING,"Failed to capture screenshot:"+ e.getMessage());    
    }
    }
    
    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}

