package Automationscriptspractice;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junitxpath {
	ChromeDriver driver;
	
	@Before
	public void beforetest() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void test() {
		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[2]/input")).sendKeys("HemanthR");
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[3]/div/input")).sendKeys("hemanth16295");
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[4]/input")).click();
	}
}
