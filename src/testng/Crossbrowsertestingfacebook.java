package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Crossbrowsertestingfacebook {
	WebDriver driver;
	
	@Parameters({"browser"})
	
	@BeforeTest
	public void beforeTest(String browser) {
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}else {
			driver = new EdgeDriver();
		}
		driver.get("https://www.facebook.com/");
	}
	
	@Parameters({"email","password"})
	
	@Test
	public void test(String email, String password) {
		WebElement emailfb = driver.findElement(By.xpath("//input[@name='email']"));
		emailfb.sendKeys(email);
		WebElement passwordfb = driver.findElement(By.xpath("//input[@name='pass']"));
		passwordfb.sendKeys(password);
		WebElement loginbuttonfb = driver.findElement(By.xpath("//button[@name='login']"));
		loginbuttonfb.click();
	}
	
}
