package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Actionsclasshandling {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		WebElement fullName = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input"));
		fullName.sendKeys("HemanthR");
		WebElement rediffMailId = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[3]/div/input"));
		//action class object create to copy and base using keyboard events
		Actions act = new Actions(driver);
		//keyDown() → Press and hold a keyboard key
		//keyUp() → Release the previously pressed key
		//CTRL+ a = select
		act.keyDown(fullName, Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
		//CTRL+ c = copy
		act.keyDown(fullName, Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
		//CTRL+ v = paste
		act.keyDown(rediffMailId, Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		//to run the above implementation
		act.perform();
		
	}
}
