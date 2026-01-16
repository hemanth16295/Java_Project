package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Draganddrop {
WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		
		WebElement debitAccountSource = driver.findElement(By.xpath("//div[@class='ui-widget-content']"));
		WebElement debitAccountDestination = driver.findElement(By.xpath("//ol[@id='bank']"));
		Actions act = new Actions(driver);
		act.dragAndDrop(debitAccountSource, debitAccountDestination).perform();
		
		WebElement debitAmountSource = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[1]/div/ul/li[4]/a"));
		WebElement debitAmountDestination = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/table/tbody/tr/td[1]/table/tbody/tr/td[2]/div/div/ol"));
		act.dragAndDrop(debitAmountSource, debitAmountDestination).perform();
		
		WebElement creditAccountSource = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[1]/div/ul/li[6]/a"));
		WebElement creditAccountDestination = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/table/tbody/tr/td[2]/table/tbody/tr/td[1]/div/div/ol"));
		act.dragAndDrop(creditAccountSource, creditAccountDestination).perform();
	
		WebElement creditAmountSource = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[1]/div/ul/li[4]/a"));
		WebElement creditAmountDestination = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/table/tbody/tr/td[2]/table/tbody/tr/td[2]/div/div/ol"));
		act.dragAndDrop(creditAmountSource, creditAmountDestination).perform();
		
		WebElement perfect = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[5]/a"));
		String perfectText = perfect.getText();
		System.out.println("Alert Text:"+perfectText);
	}
}
