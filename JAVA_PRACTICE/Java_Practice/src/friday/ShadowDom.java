package friday;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDom {

	public static void main(String[] args) throws InterruptedException, IOException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(5000);
		WebElement host = driver.findElement(By.xpath("//*[@data-testid='shadow-host']"));
		SearchContext root=host.getShadowRoot();
			WebElement shadowDiv= root.findElement(
					By.cssSelector("div"));
			
			System.out.println(shadowDiv.findElement(By.cssSelector("p")));
		//System.out.println(root.findElement(By.xpath("//p[contains(text()));
	}

}
