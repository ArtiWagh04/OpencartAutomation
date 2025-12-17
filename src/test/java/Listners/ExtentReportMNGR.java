package Listners;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportMNGR implements ITestListener {

	

	    private static ExtentReports extent;
	    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

	    // Initialize Extent Report
	    public static void initReport() {

	        if (extent == null) {

	            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	            String reportPath = System.getProperty("user.dir")
	                    + "/Reports/" + timestamp + ".html";

	            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
	            sparkReporter.config().setTheme(Theme.DARK);
	            sparkReporter.config().setDocumentTitle("Automation Test Report");
	            sparkReporter.config().setReportName("UI Test Execution");

	            extent = new ExtentReports();
	            extent.attachReporter(sparkReporter);

	            extent.setSystemInfo("OS", System.getProperty("os.name"));
	            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
	            extent.setSystemInfo("Browser", "Chrome");
	        }
	    }

	    // Create Test Entry
	    public static ExtentTest createTest(String testName) {
	        ExtentTest test = extent.createTest(testName);
	        extentTest.set(test);
	        return test;
	    }

	    // Get current running test
	    public static ExtentTest getTest() {
	        return extentTest.get();
	    }

	    // Flush Report
	    public static void flushReport() {
	        if (extent != null) {
	            extent.flush();
	        }
	    }
	    
	    @Override
	    public void onTestStart(ITestResult result) {
	        createTest(result.getMethod().getMethodName());
	        
	    }
	    
	    public void onStart(ITestContext context) {
	        initReport();   
	      }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        getTest().pass("Test Passed");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	        getTest().fail(result.getThrowable());
	    }

	    
	    @Override
	    public void onFinish(ITestContext context) {
	        flushReport();
	    }

	
	
}
