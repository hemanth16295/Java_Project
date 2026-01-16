package practicetestng;


import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class Screenshotspractice {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws IOException {
		//full page screenshot
		File file1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(file1, new File(""));
		
		//element screenshot
		WebElement checkAvailabilityButton = driver.findElement(By.xpath("//*[contains(@name,'btnchkavail')]"));
		File file2 = checkAvailabilityButton.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(file2, new File(""));
	}
}
