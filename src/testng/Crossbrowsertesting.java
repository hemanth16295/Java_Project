package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Crossbrowsertesting {
	WebDriver driver;
	
	@Parameters("browser")
	
	@BeforeTest
	public void beforeTest(String browser) {
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver(); 
		}else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver(); 
		}else {
			System.out.println("error");
		}
		driver.get("https://www.google.com/");
	}
	
	@Test
	public void test() {
		driver.findElement(By.name("q")).sendKeys("books",Keys.ENTER);
	}
	
}
