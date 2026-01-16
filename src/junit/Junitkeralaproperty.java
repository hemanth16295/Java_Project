package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junitkeralaproperty {
	ChromeDriver driver; 
	
	@Before
	public void setUp() {
		driver = new ChromeDriver(); 
		driver.get("https://keralaproperty.in/");
		driver.manage().window().maximize(); 
	}
	
	@Test
	public void login() {
		//driver.findElement(By.linkText("https://keralaproperty.in/member/login/")).click();
		driver.findElement(By.className("login")).click();
		driver.findElement(By.name("ulogin")).sendKeys("test@gmail.com"); 
		driver.findElement(By.name("upass")).sendKeys("abc123"); 
		driver.findElement(By.id("sub_logbtn")).click(); 
	}

}
