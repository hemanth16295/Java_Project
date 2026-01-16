package Automationscriptspractice;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relativepath {
	ChromeDriver driver;
	
	@Before
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		WebElement fullName = driver.findElement(By.xpath("//*[contains(@name,'name')]"));
		fullName.sendKeys("HemanthR");
		WebElement rediffMailId = driver.findElement(By.xpath("//*[contains(@name,'login')]"));
		rediffMailId.sendKeys("hemanth16295");
	}
}
