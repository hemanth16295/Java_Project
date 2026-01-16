package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Taskkeralaproperty {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		//get title
		String homePageTitle =  driver.getTitle();
		System.out.println("Home page title : " + homePageTitle);
		
		//hover ERANAKULAM district
		WebElement findPropertiesDistrictWise = driver.findElement(By.xpath("/html/body/header/div[1]/div/div/a"));
		Actions act = new Actions(driver);
		act.moveToElement(findPropertiesDistrictWise).perform();
		
		//click district
		WebElement districtDropdown = driver.findElement(By.xpath("/html/body/header/div[1]/div/div/ul/li[8]/a"));
		districtDropdown.click();
		
		//scroll down page
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		
		//click first property view details
		WebElement firstProperty = driver.findElement(By.xpath("/html/body/div[3]/div/div/div[1]/div/div/div[1]/div/div/a"));
		firstProperty.click();
		
		//quick contact
		WebElement name = driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[1]/input"));
		name.sendKeys("HemanthR");
		WebElement phone = driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[2]/input"));
		phone.sendKeys("8129726781");
		WebElement email = driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[3]/input"));
		email.sendKeys("hemanth16295@gmail.com");
		WebElement message = driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[4]/textarea"));
		message.sendKeys("Hai");
		WebElement enter = driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/input"));
		enter.click();
		
		//LOGO verification
		WebElement logocheck= driver.findElement(By.xpath("//img[@alt='Kerala Property']"));
		if(logocheck.isDisplayed() == true) {
			System.out.println("logo present");
		}else {
			System.out.println("logo not present");
		}
	}
}
