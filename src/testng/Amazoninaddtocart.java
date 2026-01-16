package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Amazoninaddtocart {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws InterruptedException {
		WebElement continueShopping = driver.findElement(By.xpath("/html/body/div/div[1]/div[3]/div/div/form/div/div/span/span/button"));
		continueShopping.click();
		WebElement amazonMobileTab = driver.findElement(By.xpath("//a[@data-csa-c-content-id='nav_cs_mobiles']"));
		amazonMobileTab.click();
		WebElement nothingPhone = driver.findElement(By.xpath("//a[@class='a-link-normal dcl-product-link']"));
		nothingPhone.click();
		//to SCROLL DOWN
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,500);");
		WebElement addToCart = driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div[5]/div[1]/div[4]/div/div[1]/div/div[1]/div/div/div[2]/div/div[2]/div/form/div/div/div[40]/div[1]/span/span/span/input"));
		addToCart.click();
	}
}
