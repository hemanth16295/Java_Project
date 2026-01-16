package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logoverification {
	ChromeDriver driver;
	
	@Before
	public void beforetest() {
		driver = new ChromeDriver();
		driver.get("https://www.rediff.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		//to check LOGO present
		WebElement logocheck= driver.findElement(By.xpath("//img[@alt='logo']"));
		if(logocheck.isDisplayed() == true) {
			System.out.println("logo present");
		}else {
			System.out.println("logo not present");
		}
	}
}
