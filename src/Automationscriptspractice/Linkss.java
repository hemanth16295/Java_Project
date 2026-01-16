package Automationscriptspractice;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Linkss {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws URISyntaxException, MalformedURLException, IOException {
		List<WebElement> list = driver.findElements(By.tagName("a"));
		
		for (WebElement lists : list) {
			String href = lists.getAttribute("href");
			URI uri = new URI(href);
			HttpURLConnection httpURLConnection = (HttpURLConnection)uri.toURL().openConnection();
			httpURLConnection.getResponseCode();
		}
	}
}
