package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junitloginautomationbyid {
	ChromeDriver driver; 
	
		@Before
		public void setUp() {
			driver = new ChromeDriver(); 
			driver.get("https://www.facebook.com/");
			driver.manage().window().maximize(); 
		}
		
		@Test
		public void login() {
			driver.findElement(By.id("email")).sendKeys("test@gmail.com"); // by id with constant value
			driver.findElement(By.id("pass")).sendKeys("abc123"); // by id with constant value
			driver.findElement(By.name("login")).click(); // by name
		}
		
		@After
		public void close() {
			//driver.close();
		}
}

