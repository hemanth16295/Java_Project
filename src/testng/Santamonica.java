package testng;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Santamonica {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://santamonicaedu.in/");
		driver.manage().window().maximize();
		//Thread.sleep(5000);
	}
	
	@Test
	public void test() throws URISyntaxException, MalformedURLException, IOException, InterruptedException {
		
		//LOGO check
		WebElement santaMonicaLogo= driver.findElement(By.id("logo-img"));
		if(santaMonicaLogo.isDisplayed() == true) {
			System.out.println("logo present");
		}else {
			System.out.println("logo not present");
		}
		
		//Broken links present check
		List<WebElement> li = driver.findElements(By.tagName("a"));
		for (WebElement links : li) {
			try {
				String href = links.getAttribute("href");
				URI uri = new URI(href);
				HttpURLConnection httpUrlConnection = (HttpURLConnection)uri.toURL().openConnection();
				int responseCode = httpUrlConnection.getResponseCode();
				if(responseCode == 200) {
					System.out.println(href + "-->" + "SUCCESS");
				}else {
					System.out.println(href + "-->" + "BROKEN OR FAILED");
				}
			}catch (Exception e) {
				System.out.println("EXCEPTION");
			}
		}
		
		//mouse hover about us menu and select our profile
		WebElement aboutUs = driver.findElement(By.xpath("//*[contains(@id,'menu-item-53')]"));
		Actions act = new Actions(driver);
		act.moveToElement(aboutUs).perform();
		
		Thread.sleep(5000);
	
		WebElement ourProfile = driver.findElement(By.xpath("//*[contains(@id,'menu-item-82')]"));
		ourProfile.click();
		
		//scroll down to the bottom of the page 
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

		//click careers
		WebElement careers = driver.findElement(By.xpath("//*[contains(@id,'menu-item-1797')]"));
		careers.click();
	}
}
