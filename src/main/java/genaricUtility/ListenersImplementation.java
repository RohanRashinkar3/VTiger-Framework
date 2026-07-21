package genaricUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplementation implements ITestListener{

	ExtentReports reports;
	ExtentTest test;
	JavaUtility jutil=new JavaUtility();
	String dateTimeStamp=jutil.getCalendarDetails("dd-MM-YYYY hh-mm-ss");
	
	
	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + "-- on test start executed");
		
		//Create field in the empty report for every @Test
		test = reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+"-- on test success executed");
		
		//Logging the status as PASS
		test.log(Status.PASS, methodName+" - Successfully executed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+"-- on test failure executed");
		
		//Logging the status as FAIL
		test.log(Status.FAIL, methodName+" - failed");
		test.log(Status.INFO, result.getThrowable());
		
		//Screenshot of webpage
		String screenshotName=methodName+"-"+dateTimeStamp;
		SeleniumUtility sutil = new SeleniumUtility();
		try {
			sutil.takeWebpageScreenshot(BaseClass.sDriver, screenshotName);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+"-- on test skipped executed");
		
		//Logging the status as SKIP
		test.log(Status.SKIP, methodName+" - Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("on start executed");
		
		//Configuration of Extent Report
		ExtentSparkReporter reporter = new ExtentSparkReporter(".\\Extent_Reports\\"+dateTimeStamp+".html");
		reporter.config().setDocumentTitle("Extent Reports");
		reporter.config().setReportName("VTiger Report");
		reporter.config().setTheme(Theme.STANDARD);
		
		//Generate an empty report
		reports = new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Base OS", "Windows");
		reports.setSystemInfo("Base URL", "http://localhost:8888/");
		reports.setSystemInfo("Base Browser", "Chrome");
		reports.setSystemInfo("Test Engineer", "Rohan");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("on finish executed");
		
		//Flushing the report
		reports.flush();
	}
}
