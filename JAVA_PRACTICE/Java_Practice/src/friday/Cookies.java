package friday;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Cookies {
	public static void main(String[] args) throws InterruptedException, IOException {
		ChromeOptions opt = new ChromeOptions();
		//opt.addArguments("--headles");
		Map<String, Object> prefs = new HashMap<>();
		
		prefs.put("profile,deafult_consent_setting_values.notifications",2);
		opt.setExperimentalOption("prefs", prefs);
		ChromeDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		//driver.get("https://www.geeksforgeeks.org/");
		driver.get("https://www.spicejet.com/");
		Thread.sleep(5000);
		Set<Cookie>cookieSet=driver.manage().getCookies();
		driver.manage().addCookie(new Cookie("testA","valueA"));
		for(Cookie cookie:cookieSet)
		{
			System.out.println(cookie.getDomain());
			System.out.println(cookie.getName());
		}
		

	}

}
