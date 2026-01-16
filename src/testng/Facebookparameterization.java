package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Facebookparameterization {
	ChromeDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Parameters({"email","password"})
	
	@Test
	public void test(String email, String password) {
		WebElement emailfb = driver.findElement(By.xpath("//input[@name='email']"));
		emailfb.sendKeys(email);
		WebElement passwordfb = driver.findElement(By.xpath("//input[@name='pass']"));
		passwordfb.sendKeys(password);
		WebElement loginbutton = driver.findElement(By.xpath("//button[@name='login']"));
		loginbutton.click();
	}
}
