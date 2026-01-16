package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdownhandling {
	ChromeDriver driver;
	
	@Before
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		WebElement fullName = driver.findElement(By.xpath("//*[contains(@name,'name')]"));
		fullName.sendKeys("HemanthR");
		
		WebElement rediffMailId = driver.findElement(By.xpath("//*[contains(@name,'login')]"));
		rediffMailId.sendKeys("hemanth16295");
		
		WebElement checkAvailability = driver.findElement(By.xpath("//*[contains(@name,'btnchkavail')]"));
		checkAvailability.click();
		
		WebElement password = driver.findElement(By.xpath("//*[contains(@name,'passwd')]"));
		password.sendKeys("abcd1234");
		
		WebElement retypePassword = driver.findElement(By.xpath("//*[contains(@name,'confirm_passwd')]"));
		retypePassword.sendKeys("abcd1234");
		
		WebElement dobDay = driver.findElement(By.xpath("//*[contains(@name,'DOB_Day')]"));
		//need to create object reference for select class for drop down handing
		Select day = new Select(dobDay);
		day.selectByValue("17");
		
		WebElement dobMonth = driver.findElement(By.xpath("//*[contains(@name,'DOB_Month')]"));
		Select month = new Select(dobMonth);
		//value is different text is correct so used selectByVisibleText
		month.selectByVisibleText("JAN");
		
		WebElement dobYear = driver.findElement(By.xpath("//*[contains(@name,'DOB_Year')]"));
		Select year = new Select(dobYear);
		year.selectByValue("1997");
		
		WebElement gender = driver.findElement(By.xpath("//*[contains(@value,'m')]"));
		if(gender.isSelected()) {
			System.out.println("male selected");
		}else {
			System.out.println("female selected");
		}
		gender.click();
		
		WebElement country = driver.findElement(By.xpath("//*[contains(@name,'country')]"));
		Select choosedCountry = new Select(country);
		choosedCountry.selectByVisibleText("India");
		
		WebElement city = driver.findElement(By.xpath("//*[contains(@name,'city')]"));
		Select choosesCity = new Select(city);
		choosesCity.selectByVisibleText("Mumbai");
		
		WebElement recoveryEmailId = driver.findElement(By.xpath("//*[contains(@name,'altemail')]"));
		recoveryEmailId.sendKeys("hemanth16295@gmail.com");
		
		WebElement mobNo = driver.findElement(By.xpath("//*[contains(@id,'mobno')]"));
		mobNo.sendKeys("8129726781");
	}
}
