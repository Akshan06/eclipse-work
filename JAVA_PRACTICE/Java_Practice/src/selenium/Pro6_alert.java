package selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pro6_alert {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(2000);
		WebElement alertBtn=driver.findElement(By.id("alert"));
		alertBtn.click();
		Thread.sleep(2000);
		Alert alertBox=driver.switchTo().alert();
		System.out.println(alertBox.getText());
		alertBox.accept(); 
	}

}
