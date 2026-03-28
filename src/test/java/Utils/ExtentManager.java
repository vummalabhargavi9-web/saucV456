package Utils;

import org.testng.ITestListener;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager implements ITestListener {

    private static ExtentReports extent;

    public static ExtentReports getExtent() {

        if (extent == null) {
        	
        	String reportPath=System.getProperty("user.dir")+"/reports/ExtentReport.html";

            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);

            reporter.config().setReportName("SauceDemo Automation Report");
            reporter.config().setDocumentTitle("Test Execution Report");
            reporter.config().setTheme(com.aventstack.extentreports.reporter.configuration.Theme.DARK);

            extent = new ExtentReports();
            extent.attachReporter(reporter);

            extent.setSystemInfo("Application", "SauceDemo");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("OS", "Windows");
            extent.setSystemInfo("Tester", "Automation User");
        }
        return extent;
    }
}
