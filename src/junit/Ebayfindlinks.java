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

public class Ebayfindlinks {
	ChromeDriver driver;
	
	@Before
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://www.ebay.com/");
	}
	
	@Test
	public void test() throws URISyntaxException, MalformedURLException, IOException {
		//e bay link list
		List<WebElement> ebaylinklist = driver.findElements(By.tagName("a"));
		
		//get all attributes 
		for(WebElement ebaylinks:ebaylinklist) {
			String href = ebaylinks.getAttribute("href");
			String hrefName = ebaylinks.getText();
			
			//open URi connection
			//add throws declaration
			URI uri = new URI(href);
			
			//convert to HTTP URL connection
			//add throws declaration
			HttpURLConnection httpUrlConnection = (HttpURLConnection)uri.toURL().openConnection();
			//to get response code
			int responseCode = httpUrlConnection.getResponseCode();
			
			if(responseCode == 200) {
				System.out.println(hrefName+ "--" + href + "-->" + "SUCCESS");
			}else {
				System.out.println(hrefName+ "--" + href + "-->" + "BROKEN OR FAILED");
			}
		}
	}
}
