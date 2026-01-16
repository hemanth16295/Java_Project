package Automationscriptspractice;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitWebElement {
	ChromeDriver driver;
	
	@Before
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		//to check LOGO present
		WebElement locatedElement =  driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/a/img"));
		if(locatedElement.isDisplayed()) {
			System.out.println("true");
		}else {
			System.out.println("false");
		}
		//to get text of an element
	}
}
