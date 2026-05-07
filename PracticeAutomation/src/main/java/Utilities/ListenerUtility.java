package Utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import BaseClassUtility.PracticeBaseClass;

public class ListenerUtility implements ITestListener, ISuiteListener{
	
	public ExtentSparkReporter spark;
	public ExtentReports report;
	public ExtentTest test;
	
	public void onStart(ISuite suite) {
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report.html");
		spark.config().setDocumentTitle("Report");
		spark.config().setReportName("Advroprt");
		spark.config().setTheme(Theme.DARK);
		
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "MacOs12");
		report.setSystemInfo("BROWSER", "chrome");
		
	}
	public void onFinish(ISuite suite) {
		report.flush();
	}
	public void onTestStart(ITestResult result) {
		report.createTest("=>=>=>"+result.getMethod().getMethodName()+"<=<=<=");
		test.log(Status.INFO, result.getMethod().getMethodName());
		
	}
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, result.getMethod().getMethodName());
	}
	public void onTestFailure(ITestResult result) {
		String testN = result.getMethod().getMethodName();
		TakesScreenshot tss = (TakesScreenshot) PracticeBaseClass.ldriver;
		String file = tss.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(file, testN);

		test.log(Status.FAIL, result.getMethod().getMethodName());
	}

}
