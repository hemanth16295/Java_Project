package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Getattributemethod {
ChromeDriver driver;
	
	@Before
	public void beforetest() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		//to get attribute value
		WebElement checkavailability= driver.findElement(By.xpath("//input[@type='button']"));
		String atrributevalue = checkavailability.getAttribute("value");
		System.out.println(atrributevalue);
	}
}
