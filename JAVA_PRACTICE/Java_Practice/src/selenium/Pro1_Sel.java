package selenium;


import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
public class Pro1_Sel {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.coforge.com/");
		Thread.sleep(4000);
		driver.findElement(By.id("input_text"))
		.sendKeys("hello");
		

	}

}
