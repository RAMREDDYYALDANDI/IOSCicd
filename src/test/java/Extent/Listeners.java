package Extent;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Base.BaseTest;
import io.appium.java_client.ios.IOSDriver;

public class Listeners extends BaseTest implements ITestListener{
	ExtentReports extent = ExtentreportsNG.configextentreports();
	ExtentTest test;
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	
	@Override
	public void onTestStart(ITestResult result)
	{
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}
	@Override
	public void onTestSuccess(ITestResult result)
	{
		test.log(Status.PASS, "Test Passed");
		
	}
	@Override
	public void onTestSkipped(ITestResult result)
	{
		extentTest.get().log(Status.SKIP, "Test Got Skipped");
	}
	@Override
	public void onTestFailure(ITestResult result)
	{
		extentTest.get().fail(result.getThrowable());
		
		try {
	        // 2. Grab the live driver instance from the test class
	        driver = (IOSDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
	        
	        // 3. Take the screenshot (Calling the method from BaseTest)
	        String filePath = screenshotfailure(result.getMethod().getMethodName(),driver);
	        
	        // 4. Attach the screenshot to the report
	        extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());

	    } catch (Exception e) {
	        // 5. Catch any Reflection or IO errors here
	        e.printStackTrace();
	    }
	}
	
	@Override
	public void onFinish(ITestContext context)
	{
		extent.flush();
	}



}
