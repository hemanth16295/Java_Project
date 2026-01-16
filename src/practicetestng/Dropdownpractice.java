package practicetestng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Dropdownpractice {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		
		WebElement dayElement = driver.findElement(By.xpath("//*[contains(@name,'DOB_Day')]"));
		Select day = new Select(dayElement);
		day.selectByVisibleText("01");
		
		WebElement monthElement = driver.findElement(By.xpath("//*[contains(@name,'DOB_Month')]"));
		Select month = new Select(monthElement);
		month.selectByVisibleText("JAN");
		
		WebElement yearElement = driver.findElement(By.xpath("//*[contains(@name,'DOB_Year')]"));
		Select year = new Select(yearElement);
		year.selectByVisibleText("2013");
		
	}
}
