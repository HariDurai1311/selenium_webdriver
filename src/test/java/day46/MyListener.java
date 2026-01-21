package day46;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener  	 {
	
	public void onTestStart(ITestResult result) {
	    System.out.println("Testing started");
	  }

	  
	public void onTestSuccess(ITestResult result) {
		System.out.println("Testing passed");
	  }

	  
	public void onTestFailure(ITestResult result) {
		System.out.println("Testing failed");
	  }

	 
	public void onTestSkipped(ITestResult result) {
		System.out.println("Testing skipped");
	  }

	 
	public void onStart(ITestContext context) {
		System.out.println("Test execution started");
	  }

	 
	public void onFinish(ITestContext context) {
		System.out.println("Testing completed");
	  }
	}



