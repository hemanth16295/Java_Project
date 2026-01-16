package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Guru99fileuploaddemo {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws InterruptedException{
		WebElement chooseFile = driver.findElement(By.xpath("//input[@name='uploadfile_0']"));
		chooseFile.sendKeys("C:\\Users\\HEMANTH.R\\Downloads\\sql_advanced certificate.pdf");
		WebElement iAcceptCheckbox = driver.findElement(By.xpath("//input[@id='terms']"));
		iAcceptCheckbox.click();
		WebElement submitButton = driver.findElement(By.id("submitbutton"));
		submitButton.click();
		Thread.sleep(3000);
		WebElement buttonText = driver.findElement(By.xpath("/html/body/div[2]/div/div/div[2]/form/ul/li/div[2]/h3/center"));
		String text = buttonText.getText();
		System.out.println("Button Text:"+text);
	}
}
