package testng;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowhandling {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		String googleTitle = driver.getTitle();
		System.out.println("Google Title"+googleTitle);
		
	}
	
	@Test
	public void test() {
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		String facebookTitle = driver.getTitle();
		System.out.println("Google Title"+facebookTitle);
		//driver.close();
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		String ebayTitle = driver.getTitle();
		System.out.println("Google Title"+ebayTitle);
		
		ArrayList<String> windowDetails = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(windowDetails.get(1));
		String title = driver.getTitle();
		System.out.println("TITLE:"+title);
		
	}
	
}
