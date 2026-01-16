package junit;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {
	ChromeDriver driver;
	
	@Before
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws IOException {
		//to take screenshot of full page need to use combination of getScreenshot method and TakeScreenShot interface
		//need to type cast to file type
		File screenShot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		//to copy file to storage location
		FileHandler.copy(screenShot, new File("D:\\Screenshot\\screenshotfullpage.png"));
		
		//to take element screenshot
		WebElement checkAvailabilityButton = driver.findElement(By.xpath("//*[contains(@name,'btnchkavail')]"));
		File elementScreenshot = checkAvailabilityButton.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(elementScreenshot, new File("./screenshot/elementscreenshot.png"));
	}
}
