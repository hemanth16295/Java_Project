package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

//JUNIT
//without using main class
//executing will be faster
//standard code for automation
//code REUSABILITY

public class Titleverificationjunit {
	ChromeDriver driver; //instance variable
	
	//before test
	@Before
	public void setUp() {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize(); //to make browser window full screen 
	}
	
	//actual test implementation
	@Test
	public void titleVerification() {
		String expectedTitle = "Google";
		String actualTitle = driver.getTitle();
		if(expectedTitle.equals(actualTitle)) {
			System.out.println("Test pass");
		}else {
			System.out.println("Test failed");
		}
	}
	
	//after test
	@After
	public void close() {
		driver.quit();
		driver.close();
	}
	
}
