package testng;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileuploadrobotclass {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://www.ilovepdf.com/excel_to_pdf");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws AWTException, InterruptedException {
		//upload button click
		WebElement uploadButton = driver.findElement(By.xpath("//a[@id='pickfiles']"));
		uploadButton.click();
		fileUpload("C:\\Users\\HEMANTH.R\\Downloads\\Labour_Payroll_Summary_250321_071526.xls");
	}

	private void fileUpload(String path) throws AWTException, InterruptedException {
		//string selection class object
		// to convert file path as string and store
		StringSelection str = new StringSelection(path);
		//copy to clip board
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		
		//robot class object
		Robot rob = new Robot();
		
		Thread.sleep(3000);
		
		//paste
		rob.keyPress(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_CONTROL);
		
		//enter key press
		rob.keyPress(KeyEvent.VK_ENTER);
		rob.keyRelease(KeyEvent.VK_ENTER);
		
		//Thread.sleep(3000);
		
		//IMPLICIT WAIT
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		//EXPLICIT WAIT
		//need to create object first
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("processTask")));
		
//		WebElement convertButton = driver.findElement(By.id("processTask"));
//		convertButton.click();
	}
}
