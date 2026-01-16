package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Containslocatevaluepass {
	ChromeDriver driver;
	
	@Before
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		WebElement fullname = driver.findElement(By.xpath("//*[contains(@name,'name')]"));
		fullname.sendKeys("HemanthR");
		WebElement rediffmailid  = driver.findElement(By.xpath("//*[contains(@id,'login')]"));
		rediffmailid.sendKeys("hemanth16295");
		WebElement checkavailability  = driver.findElement(By.xpath("//*[contains(@name,'btnchkavail')]"));
		checkavailability.click();
	}
}
