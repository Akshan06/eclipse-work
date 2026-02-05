package stepDefinitions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import java.util.List;
import java.util.OptionalInt;
import org.openqa.selenium.WebElement;
import base.Base;
import io.cucumber.java.en.*;
import pageObjects.PriceFilterPage;
 
public class LoginStep extends Base{
	Select select;
	String rangeValue;
	PriceFilterPage priceFilterPage;
	private static final Logger Logger =(Logger) LogManager.getLogger(LoginStep.class);
	
	@Given("user is on the search screen")
	public void user_is_on_the_search_screen() {
		try {
			Logger.debug("Code has reached given method");
			driver.get(this.getUrl());
			Logger.debug("URL is Launched");
			driver.manage().window().maximize();
			Logger.debug("Maximized Happened");
			Thread.sleep(5000);
			this.priceFilterPage = new PriceFilterPage(driver);
			this.priceFilterPage.getCheckBox().click();
			Logger.debug("Checkbox got clicked");
		}
		catch(Exception ex) {
			Logger.fatal("Exception in given:"+ex.getMessage());
		}
	}

	@When("dropdown Filter by price is clicked")
	public void dropdown_filter_by_price_is_clicked() {
	    try {
	    	Thread.sleep(3000);
	    	select = new Select(this.priceFilterPage.getPriceSelect());
	    	Logger.debug("Price Filter  is selected");
	    	Thread.sleep(3000);
	    }
		catch(Exception ex) {
			Logger.fatal("Exception in when:"+ex.getMessage());

		}
	}
	
	@When("Range {string} is selected")
	public void range_is_selected(String range) {
		try {
			rangeValue = range;
			select.selectByVisibleText(rangeValue);
			Logger.fatal("Dropdown is selected"+range);

			Thread.sleep(3000);
		}
	    catch(Exception ex) {
			Logger.fatal("Exception in given:"+ex.getMessage());

		}
	}
	
	@Then("price is validated")
	public void price_is_validated() {
		try {
			Thread.sleep(3000);
			OptionalInt result = OptionalInt.empty();
			List<WebElement> priceList = this.priceFilterPage.getPriceList();

			if (rangeValue.contains("Below")) {
			    System.out.println("Below started");
			    rangeValue = rangeValue.replaceAll("[^0-9]", "");
			    int threshold = Integer.parseInt(rangeValue);

			    result = priceList.stream()
			            .limit(3) 
			            .map(s -> s.getText())
			            .map(s -> s.replaceAll("[^0-9]", ""))
			            .filter(s -> !s.isEmpty())
			            .mapToInt(Integer::parseInt)
			            .filter(s -> s > threshold) // violation: price ABOVE the 'Below' threshold
			            .findAny();

			    System.out.println("Below Ended");
			    Logger.debug("Below Ended");
			}
			else if (rangeValue.contains("-")) {
				Logger.debug("Between Started");
			    System.out.println("Between Started");
			    rangeValue = rangeValue.replaceAll("[^0-9-]", "");
			    String minValue = rangeValue.split("-")[0];
			    String maxValue = rangeValue.split("-")[1];
			    int min = Integer.parseInt(minValue);
			    int max = Integer.parseInt(maxValue);

			    result = priceList.stream()
			            .map(s -> s.getText())
			            .map(s -> s.replaceAll("[^0-9]", ""))
			            .filter(s -> !s.isEmpty())
			            .mapToInt(Integer::parseInt)
			            .filter(s -> s < min || s > max) // violation: outside range
			            .findAny();

			    System.out.println("Between Ended");
			    Logger.debug("Between Ended");
			}
			else if (rangeValue.contains("Above")) {
				Logger.debug("Above Started");
			    System.out.println("Above Started");
			    rangeValue = rangeValue.replaceAll("[^0-9]", "");
			    int threshold = Integer.parseInt(rangeValue);

			    result = priceList.stream()
			            .map(s -> s.getText())
			            .map(s -> s.replaceAll("[^0-9]", ""))
			            .filter(s -> !s.isEmpty())
			            .mapToInt(Integer::parseInt)
			            .filter(s -> s < threshold) // violation: price BELOW 'Above' threshold
			            .findAny();

			    System.out.println("Above Ended");
			    Logger.debug("Above Ended");
			}

			if (result.isPresent()) {
			    Assert.assertTrue(false, "Price filter validation failed. Found out-of-range price.");
			}		}
	   catch(Exception ex) {
			Logger.fatal("Exception in :"+ex.getMessage());

		}
	}
	@Then("browser is closed")
	public void browser_is_closed() {
	    
	    System.out.println("then");
	}

}

 