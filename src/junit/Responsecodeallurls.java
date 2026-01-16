package junit;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Responsecodeallurls {
	ChromeDriver driver;
	
	@Before
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	
	@Test
	public void test() throws URISyntaxException, MalformedURLException, IOException {
		List<WebElement> links = driver.findElements(By.tagName("a"));
		for(WebElement amazonlinks: links) {
			 String link = amazonlinks.getAttribute("href");
			 //open connection as URI
			 URI uri = new URI(link);
			 //type cast
			 HttpURLConnection httpurlcon = (HttpURLConnection)uri.toURL().openConnection();
			 int responseCode = httpurlcon.getResponseCode();
			 if(responseCode == 200) {
					System.out.println(link+"----"+"Success");
				}else {
					System.out.println(link+"----"+"Not Success");
				}
		}
	}
}
