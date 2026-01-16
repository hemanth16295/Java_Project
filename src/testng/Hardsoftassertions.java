package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Hardsoftassertions {
	WebDriver driver;

    @BeforeTest
    public void beforeTest() {
        driver = new ChromeDriver();
        driver.get("https://www.ebay.com/");
        driver.manage().window().maximize();
    }
    
    @Test
    public void test1() {
    	String expectedTitle = "Electronics, Cars, Fashion, Collectibles & More | eBay";
    	String actualTitle = driver.getTitle();
    	//assertion using assert class methods are called hard assertion
    	//assert class method
    	//if assertion condition fails code after that will not execute or run into errors
    	Assert.assertEquals(expectedTitle, actualTitle);
    }
    
    @Test
    public void test2() {
    	System.out.println("test2");
    }
}
