package listeners;

import java.awt.Desktop;
import java.beans.SimpleBeanInfo;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.apache.commons.io.FileUtils;
import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import baseTest.baseSeleniumTest;

public class listenersClass implements ITestListener {
	public ExtentSparkReporter sparkReporter;   // UI ( dark theme, where info should be displayed; look & feel of report)
	public ExtentReports extent;   // populating common info of the report ( who is executing, which browser etc)
	public ExtentTest test;  // creating test case entries in the report and update the status of the test methods)
	String reportName;
	
	public void onStart(ITestContext testContext) {   
		
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		reportName = "Test-Report-" + timeStamp + ".html";
		
		sparkReporter = new ExtentSparkReporter("./reports/" + reportName);
		
//		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+ "/reports/myReport.html"); // hardcoded
		sparkReporter.config().setDocumentTitle("Automation Report");
		sparkReporter.config().setReportName("Functional Testing");
		sparkReporter.config().setTheme(Theme.STANDARD);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("Tester", "Roja Pandiripalli");
		// also add Environment QA, OS Windows, BrowserName Chrome
		extent.setSystemInfo("Application", "Application Name");
		extent.setSystemInfo("Module", " ");
		extent.setSystemInfo("Sub Module", " ");
		extent.setSystemInfo("User Name", System.getProperty("user.name")); // not hard coding
		
		//If parameters are in the XML then
		String os = testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System", os);
		
		String browser = testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);
		//If used Groups in testng.xml then use this
		List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty()) {
			extent.setSystemInfo("Groups", includedGroups.toString());
		}
	}
	
	public void onTestSuccess(ITestResult result) {
		
		test = extent.createTest(result.getTestClass().getName());  // creates a new entry in the report
		test.assignCategory(result.getMethod().getGroups());
	     test.log(Status.PASS, result.getName() + " got executed Succesfully ");  // update status p/f/s	
	     }
	
	public void onTestFailure(ITestResult result) {  
		
		Object testInstance = result.getInstance();
		WebDriver driver = ((baseSeleniumTest) testInstance).driver;
		 test = extent.createTest(result.getTestClass().getName());	
			test.assignCategory(result.getMethod().getGroups());
	     test.log(Status.FAIL, result.getName() + "got failed");
	     test.log(Status.INFO, result.getThrowable().getMessage() );  // gives error message
	    
	     try {
	    	 String imagePath = new baseSeleniumTest().getScreenshot(result.getName(), driver);
	    	 test.addScreenCaptureFromPath(imagePath);
	     }catch(Exception e) {
	    	 e.printStackTrace();
	     }
		 }
	
	public void onTestSkipped(ITestResult result) {  
		 test = extent.createTest(result.getTestClass().getName());
			test.assignCategory(result.getMethod().getGroups());
	     test.log(Status.SKIP,  result.getName() + "got skipped"); 
	     test.log(Status.INFO, result.getThrowable().getMessage()); 
	}
	public void onFinish(ITestContext context) {
			extent.flush();
			
			String pathOfExtentReport = System.getProperty("user.dir") + "/reports/" + reportName;
			File extentReport = new File(pathOfExtentReport);
			
			try {
				Desktop.getDesktop().browse(extentReport.toURI());
			}catch(Exception e) {
				e.printStackTrace();
			}
			
			
//			  try {
//			  URL url = new URL("file:///" + System.getProperty("user.dir") + "/reports/" + reportName);
//			  // Create the email message
//			  ImageHtmlEmail email = new ImageHtmlEmail();
//			  email.setDataSourceResolver(new DataSourceUrlResolver(url));
//			  email.setHostName("smtp.googleemail.com");
//			  email.setSmtpPort(465);
//			  email.setAuthenticator(new DefaultAuthenticator("rojap217@gmail.com", "17217f@rc"));
//			  email.setSSLOnConnect(true);
//			  email.setFrom("rojap217@gmamil.com"); //sender
//			  email.setSubject("Test Results");
//			  email.setMsg("Please find Attached Report.....");
//			  email.addTo("purnachandraraotirungari@gmail.com"); // reciever
//			  email.attach(url, "extent report" , "please check report");
//			  email.send();
//			
//			  }catch(Exception e) {
//				  e.printStackTrace();
//			  }
	}
}