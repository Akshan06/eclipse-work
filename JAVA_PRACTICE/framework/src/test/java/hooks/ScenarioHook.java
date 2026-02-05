package hooks;
import java.io.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;

import base.Base;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
 
public class ScenarioHook  extends Base{
		@Before
		public void setupA(){
			driver = new ChromeDriver();
		}
		
		@After
		public void tearDown(Scenario scenario)
		{
			  if (!scenario.isFailed()) {
		            byte[] screenshot =
		                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

		            Allure.addAttachment(
		                    "Screenshot",
		                    new ByteArrayInputStream(screenshot)
		            );
		        }
		    
			driver.quit();
		}
		@BeforeAll
		public static void suiteStart() {
			System.out.println("test suite started");
		}
		@AfterAll
		public static void suiteEnd() {
			System.out.println("test suite ended");
		}
		
		
	}
	
	