package bruhday;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.*;

public class Page_Object {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://www.engineerdiaries.com/");

		Thread.sleep(4000);
		driver.manage().window().maximize();
		SearchPage search=new SearchPage(driver);
		search.getSearchBox(driver).sendKeys("Rose");
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[text()='Add to cart']"));

	}

}
