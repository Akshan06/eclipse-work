package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Pro4_Input {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(2000);
		//WebElement inputBox=driver.findElement(By.id("input_text"));
		//inputBox.clear();
		//Thread.sleep(2000);
		//inputBox.sendKeys("hello all");
		//List<WebElement>radioBtnList=driver.findElements(By.name("gender"));
		//radioBtnList.get(1).click();
		//List<WebElement>checkBox=driver.findElements(By.name("programmingLang"));
		//checkBox.get(2).click();
		//Thread.sleep(20);
		//checkBox.get(4).click();
		//List<WebElement>radioBtnList=driver.findElements(By.name("gender"));
		//radioBtnList.get(1).click();
		//driver.findElement(By.id("date")).sendKeys("31-01-2027");
		WebElement country=driver.findElement(By.id("country"));
		Select selectCountry=new Select(country);
		//selectCountry.selectByIndex(12);
		//Thread.sleep(20);
		//selectCountry.selectByVisibleText("Russia");
		Thread.sleep(2000);
		selectCountry.selectByValue("japan");
		
		/*WebElement input2=driver.findElement(By.id("input_text"));
		System.out.println(input2.getAttribute("placeholder"));
		System.out.println(input2.getTagName());
		System.out.println(input2.getText());
		System.out.println(input2.getRect().getX());
		System.out.println(input2.getSize().getHeight()); */
		
		
		WebElement disableBtn=driver.findElement(By.xpath("/html/body/div/div[2]/div/div/section[4]/div/div/button"));
		System.out.println("Enabled:"+disableBtn.isEnabled());
		
		WebElement dropSelect=driver.findElement(By.xpath("/html/body/div/div[2]/div/div/section[4]/div/div/button"));
		System.out.println("Enabled:"+dropSelect.isSelected());
		
		WebElement inputDisplay=driver.findElement(By.id("hiddenInput1"));
		System.out.println("Displayed"+inputDisplay.isDisplayed());
		System.out.println(disableBtn.getCssValue("background"));
		

	}

}
