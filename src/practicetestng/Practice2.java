package practicetestng;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Practice2 {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://www.ilovepdf.com/excel_to_pdf");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws AWTException, InterruptedException {
		WebElement selectExcelfilesButton = driver.findElement(By.id("pickfiles"));
		selectExcelfilesButton.click();
		String path = "C:\\Users\\HEMANTH.R\\Downloads\\issues (19).csv";
		StringSelection str = new StringSelection(path);
		java.awt.Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		Robot rob = new Robot();
		
		Thread.sleep(3000);
		
		rob.keyPress(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_CONTROL);
		
		rob.keyPress(KeyEvent.VK_ENTER);
		rob.keyRelease(KeyEvent.VK_ENTER);
		
		Thread.sleep(3000);
	}
}
