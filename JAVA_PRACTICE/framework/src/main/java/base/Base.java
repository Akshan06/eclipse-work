package base;
 
import java.util.*;
import java.io.*;
import org.openqa.selenium.*;
 
public class Base {
	public static WebDriver driver;
	public String getUrl() throws Exception {
		Properties prop = new Properties();
		prop.load(new FileInputStream("C:\\Users\\Akshan.Khanna\\eclipse-workspace\\JAVA_PRACTICE\\framework\\src\\main\\java\\data.properties"));
	
		return prop.getProperty("url");
	}
}