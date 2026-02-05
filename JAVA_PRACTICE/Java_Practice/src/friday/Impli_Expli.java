/*package friday;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Impli_Expli {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.engineerdiaries.com/selenium");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(1));
		Thread.sleep(5000);	
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		Wait wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(2))
				.ignoring(NoSuchElementException.class);
		//wait.until(ExpectedConditions.elementToBeClickable(By.id("input_text234"))).sendKeys(":java");
		//Thread.sleep(2000);
		//driver.findElement(By.id("input_text222")).clear();
		//WebElement inputBox=driver.findElement(By.id("input_text"));
		//inputBox.clear();
		//Thread.sleep(2000);
		//inputBox.sendKeys("hello all");

	}

}*/
