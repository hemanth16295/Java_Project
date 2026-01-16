package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerthandling {
	ChromeDriver driver;
	
	@Before
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("file:///C:/Users/HEMANTH.R/Desktop/alert.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		WebElement displayAlertBox = driver.findElement(By.xpath("//input[@value='Display alert box']"));
		displayAlertBox.click();
		//alert interface used to handle alerts
		Alert a = driver.switchTo().alert();
		//to get text content we need to use getText method before accepting the alert
		String alertText = a.getText();
		System.out.println("Alert Text:"+alertText);
		//to accept alert
		a.accept();
		WebElement firstName = driver.findElement(By.xpath("//input[@name='firstname']"));
		firstName.sendKeys("Hemanth");
		WebElement lastName = driver.findElement(By.xpath("//input[@name='lastname']"));
		lastName.sendKeys("R");
		WebElement submit = driver.findElement(By.xpath("//input[@value='Submit']"));
		submit.click();
	}
}
