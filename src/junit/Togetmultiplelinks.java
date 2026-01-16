package junit;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Togetmultiplelinks {
	
	//LIST 
	
	ChromeDriver driver;
	
	@Before
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		//to get all links in the page and store in lists
		List<WebElement> links = driver.findElements(By.tagName("a"));
		int linkCount = links.size();
		System.out.println("link count:"+ linkCount);
		
		for(WebElement linkdetails: links) {
			String link = linkdetails.getAttribute("href");
			String linkText = linkdetails.getText();
			System.out.println(linkText+ "->" + link);
		}
	}
}
