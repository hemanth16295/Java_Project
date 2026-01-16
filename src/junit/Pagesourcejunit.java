package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pagesourcejunit {
     WebDriver driver; //interface
	
	//before test
	@Before
	public void setUp() {
		driver = new ChromeDriver(); //instance of interface
		driver.get("https://www.google.com/");
		driver.manage().window().maximize(); //to make browser window full screen 
	}
	
	//actual test implementation
	@Test
	public void pageSource() {
		String pageSource = driver.getPageSource();
		if(pageSource.contains("Gmail")){
			System.out.println("Contains");
		}else {
			System.out.println("Not Contains");
		}
	}
	
	//after test
	@After
	public void close() {
		driver.quit();
		driver.close();
	}
}
