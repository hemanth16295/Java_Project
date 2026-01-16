package Automationscriptspractice;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Links {
	ChromeDriver driver;
	
	@Before
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_6o3s351fev_e&adgrpid=150668181581&hvpone=&hvptwo=&hvadid=674842289449&hvpos=&hvnetw=g&hvrand=17594858974778758454&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9040210&hvtargid=kwd-300061672064&hydadcr=5621_2359492&gad_source=1");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		//List
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		//Total links count
		int linksCount = links.size();
		System.out.println("Links Count:"+linksCount);
		System.out.println("-----------------------");
		
		//links printing
		for(WebElement linksPrint: links) {
			String link = linksPrint.getAttribute("href");
			String linkText = linksPrint.getText();
			System.out.println(link+ "-->" + linkText);
		}
	}
}
