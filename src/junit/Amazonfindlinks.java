package junit;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazonfindlinks {
	ChromeDriver driver;
	
	@Before
	public void beforeTest() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/l/21557580031/?_encoding=UTF8&pd_rd_w=piDKs&content-id=amzn1.sym.c08fc9f2-a342-409b-876c-0a73480b0d0d&pf_rd_p=c08fc9f2-a342-409b-876c-0a73480b0d0d&pf_rd_r=K8BM390G2VZRAAQ9STPJ&pd_rd_wg=N1fq3&pd_rd_r=ee0e0a69-8371-4261-a8c5-04796b6cfdbb&ref_=pd_hp_d_hero_unk");
		Thread.sleep(3000);
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		//to find and locate all links by tag name
		List<WebElement> amazonLinks = driver.findElements(By.tagName("a"));
		int linkcount = amazonLinks.size();
		for(WebElement amazonLinkDetails: amazonLinks) {
			String links = amazonLinkDetails.getAttribute("href");
			String linkText = amazonLinkDetails.getText();
			System.out.println(linkText+ "-->" + links);
		}
		System.out.println("----------------------------");
		System.out.println("Total link count:"+ linkcount);
	}
}
