package practicetestng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Practice1 {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://www.google.com/?zx=1766070373048&no_sw_cr=1");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws InterruptedException {
		WebElement googleSearch = driver.findElement(By.name("q"));
		googleSearch.sendKeys("hot wheels");
		Thread.sleep(3000);
		WebElement googleSearchButtonClick = driver.findElement(By.xpath("//input[@name='btnK']"));
		googleSearchButtonClick.click();
	}
}
