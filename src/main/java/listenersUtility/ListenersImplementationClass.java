//package listenersUtility;
//
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.testng.ISuite;
//import org.testng.ISuiteListener;
//import org.testng.ITestListener;
//import org.testng.ITestResult;
//import org.testng.Reporter;
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.Status;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//import com.aventstack.extentreports.reporter.configuration.Theme;
//
//import baseClassUtility.BaseClass;
//import genericUtility.JavaUtility;
//
//public class ListenersImplementationClass implements ISuiteListener, ITestListener{
//	
//		JavaUtility jutil= new JavaUtility();
//		ExtentReports report;
//		ExtentTest test;
//		@Override
//		public void onTestStart(ITestResult result) {
//			String tcName = result.getMethod().getMethodName();
//			Reporter.log("=======STARTED======"+tcName, true);
//			 test = report.createTest(tcName);
//		}
//
//		@Override
//		public void onTestSuccess(ITestResult result) {
//			String tcName = result.getMethod().getMethodName();
//			Reporter.log("=======SUCCESS======"+tcName, true);
//		}
//
//		@Override
//		public void onTestFailure(ITestResult result) {
//			String tcName = result.getMethod().getMethodName();
//			test= report.createTest(tcName);
//			String time = jutil.dateForScreenshot();
//			Reporter.log("=======FAILED======"+tcName, true);
//			TakesScreenshot tks= (TakesScreenshot) BaseClass.sDriver;
//			String ss = tks.getScreenshotAs(OutputType.BASE64);
//			test.addScreenCaptureFromBase64String(ss);
//			test.log(Status.FAIL, "=======FAILED======");
//		}
//
//		@Override
//		public void onTestSkipped(ITestResult result) {
//			String tcName = result.getMethod().getMethodName();
//			Reporter.log("=======SKIPPED======"+tcName, true);
//		}
//
//		@Override
//		public void onStart(ISuite suite) {
//			Reporter.log("Report configuration", true);
//			String time = jutil.dateForScreenshot();
//			ExtentSparkReporter spark= new ExtentSparkReporter("./AdvanceReports/Report_"+time+".html");
//			spark.config().setTheme(Theme.STANDARD);
//			spark.config().setDocumentTitle("PharmEasy");
//			spark.config().setReportName("PharmEasy-Report");
//			report= new ExtentReports();
//			report.attachReporter(spark);
//			report.setSystemInfo("OS", "Windows11");
//			report.setSystemInfo("Browser", "Chrome");
//			report.setSystemInfo("Author", "Melody");
//			
//		}
//
//		@Override
//		public void onFinish(ISuite suite) {
//			Reporter.log("Report Back up", true);
//			report.flush();
//		}
//		


package listenersUtility;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import baseClassUtility.BaseClass;
import genericUtility.JavaUtility;

public class ListenersImplementationClass implements ISuiteListener, ITestListener {

    JavaUtility jutil = new JavaUtility();
    ExtentReports report;
    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        String tcName = result.getMethod().getMethodName();
        Reporter.log("=======STARTED====== " + tcName, true);
        test = report.createTest(tcName)
                     .assignCategory(result.getMethod().getGroups()) // Adds groups if used
                     .assignAuthor("Melody"); // Default author name
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String tcName = result.getMethod().getMethodName();
        Reporter.log("=======SUCCESS====== " + tcName, true);
        test.log(Status.PASS, "Test Passed Successfully: " + tcName);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String tcName = result.getMethod().getMethodName();
        Reporter.log("=======FAILED====== " + tcName, true);

        Throwable exception = result.getThrowable();
        if (exception != null) {
            test.log(Status.FAIL, "Exception: " + exception.getMessage());
        }

        // Take Screenshot in Base64 format
        TakesScreenshot tks = (TakesScreenshot) BaseClass.sDriver;
        String ss = tks.getScreenshotAs(OutputType.BASE64);
        test.addScreenCaptureFromBase64String(ss, "Failure Screenshot");

        test.log(Status.FAIL, "Test Case Failed: " + tcName);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String tcName = result.getMethod().getMethodName();
        Reporter.log("=======SKIPPED====== " + tcName, true);
        test.log(Status.SKIP, "Test Skipped: " + tcName);
    }

    @Override
    public void onStart(ISuite suite) {
        Reporter.log("Report configuration started", true);
        String time = jutil.dateForScreenshot();
        ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReports/Report_" + time + ".html");
        
        // Good Theme and Branding
        spark.config().setTheme(Theme.DARK);
        spark.config().setDocumentTitle("PharmEasy Automation Report");
        spark.config().setReportName("PharmEasy Test Execution Report");
        spark.config().setEncoding("UTF-8");
        
        report = new ExtentReports();
        report.attachReporter(spark);
        
        // System Info for Better Report
        report.setSystemInfo("OS", "Windows 11");
        report.setSystemInfo("Browser", "Chrome");
        report.setSystemInfo("Author", "Melody");
    }

    @Override
    public void onFinish(ISuite suite) {
        Reporter.log("Report Backup & Flush", true);
        report.flush();
    }
}

//		
//
//
//}
