package report;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportEgTest {
	ExtentSparkReporter reporter;
	@BeforeTest
	public void config()
	{
		String path=System.getProperty("user.dir")+"\\report\\index.html";
		reporter =new ExtentSparkReporter(path);
		reporter.config().setReportName("Tester: TERTERABC");
		reporter.config().setDocumentTitle("Tests on 9thOct");
		
	}
	@Test
	
	public void test() {
		ExtentReportEgTest extent = new ExtentReportEgTest();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Selenium Driver","4");
		extent.setSystemInfo("JDK","15");
		ExtentTest test=extent.createTest("Blogging sites");
		test.pass("Geeks for Geeks passed");
		test.pass("Tutoiralspoint passed");
		test.pass("Javatpoint passed");
		test.fail("Amazon failed");
	}

}
