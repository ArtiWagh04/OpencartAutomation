package Listners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListnerClass implements ITestListener{

	public void onTestStart(ITestResult result) {
	    // not implemented
		System.out.println("On test start will execute for every test case");
	  }
	
	public void onTestSuccess(ITestResult result) {
		    // not implemented
		System.out.println("test passed");
		  }
	 
	public void onTestFailure(ITestResult result) {
		    // not implemented
		System.out.println("test failed");
		  }
	 
	public void onStart(ITestContext context) {
		    // not implemented
		System.out.println("on start method will excute only once");
		  }
	 
	public void onFinish(ITestContext context) {
		    // not implemented
		System.out.println("tets finish - will execute after completion of all the test cases");
		  }
	 
	
	
}
