package friday;
import java.time.Duration;
import java.util.NoSuchElementException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Example {

	public static void main(String[] args) throws InterruptedException {    
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akshan.Khanna/Downloads/example3%20(1).html");
		//driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(1));
		//Thread.sleep(5000);	
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf
				(driver.findElement(By.id("foodHeading"))));
		wait.until(ExpectedConditions.visibilityOf
				(driver.findElement(By.id("category"))));
		driver.findElement(By.xpath("//*[text()='Dessert']")).click();
		driver.findElement
		(By.xpath("//*[text()='Brownie']/following-sibling-button")).click();
		wait.until(ExpectedConditions.textToBe(By.id("cartCount"),"1"));
		driver.findElement(By.id("confirmOrderBtn")).click();
		driver.findElement(By.id("closePopupBtn")).click();
		
		
		
		
		
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		//Wait wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10))
				//.pollingEvery(Duration.ofSeconds(2))
				//.ignoring(NoSuchElementException.class);
		//wait.until(ExpectedConditions.elementToBeClickable(By.id("input_text234"))).sendKeys(":java");
		//Thread.sleep(2000);
		//driver.findElement(By.id("input_text222")).clear();
		//WebElement inputBox=driver.findElement(By.id("input_text"));
		//inputBox.clear();
		//Thread.sleep(2000);
		//inputBox.sendKeys("hello all");

	}

}
