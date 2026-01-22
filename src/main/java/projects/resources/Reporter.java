package projects.resources;

import org.testng.annotations.BeforeTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Reporter {
	
	@BeforeTest
	public void reportCreation()
	{
		String reportPath=System.getProperty("user.dir")+"//test-reports//index.html";
		ExtentSparkReporter reporter =new ExtentSparkReporter(reportPath);
		reporter.config().setReportName("Error Reports");
		reporter.config().setDocumentTitle("Documents Reports");
		
		ExtentReports extent=new ExtentReports();
		extent.attachReporter(reporter);
		
	}
	
	
	

}
