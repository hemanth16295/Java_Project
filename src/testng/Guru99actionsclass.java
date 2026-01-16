package testng;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Guru99actionsclass {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws InterruptedException {
		
		WebElement rightClickMe = driver.findElement(By.xpath("/html/body/span"));
		Actions act = new Actions(driver);
		act.contextClick(rightClickMe);
		act.perform();
		
		WebElement copy = driver.findElement(By.xpath("/html/body/ul/li[3]/span"));
		copy.click();
		Alert copyAlert = driver.switchTo().alert();
		String copyAlertText = copyAlert.getText();
		System.out.println("Copy Alert Text:"+copyAlertText);
		copyAlert.accept();
		
	    WebElement doubleClickMe = driver.findElement(By.xpath("/html/body/button"));
		act.doubleClick(doubleClickMe);
		
		act.perform();		
		
		Alert a = driver.switchTo().alert();
		String alertText = a.getText();
		System.out.println("Alert Text:"+alertText);
		a.accept();
	}
}
