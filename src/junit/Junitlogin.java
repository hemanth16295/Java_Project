package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junitlogin {
	ChromeDriver driver; 
	
		@Before
		public void setUp() {
			driver = new ChromeDriver(); 
			driver.get("https://www.facebook.com/");
			driver.manage().window().maximize(); 
		}
		
		@Test
		public void login() {
			driver.findElement(By.name("email")).sendKeys("test@gmail.com");
			driver.findElement(By.name("pass")).sendKeys("abc123");
			driver.findElement(By.name("login")).click();
		}
		
}
