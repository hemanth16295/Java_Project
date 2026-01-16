package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//relative XPATh

public class Relativexpathfacebook {
	ChromeDriver driver;
	
	@Before
	public void beforetest() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		//coding standard to store find element value as web element type
		WebElement email = driver.findElement(By.xpath("//input[@name='email']"));
		email.sendKeys("hemanth16295@gmail.com");
		WebElement password = driver.findElement(By.xpath("//input[@name='pass']"));
		password.sendKeys("qwerty@1234");
		WebElement loginbutton = driver.findElement(By.xpath("//button[@name='login']"));
		loginbutton.click();
	}
}
