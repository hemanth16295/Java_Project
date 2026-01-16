package testng;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGDemo {
	ChromeDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		System.out.println("beforeTest");
	}
	
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("beforeMethod");
	}
	
	//setting priority for test
	//if no priority is set alphabet order of method may execute
	@Test(priority = 3,groups = {"sanity"})
	public void test1() {
		System.out.println("test1");
	}
	//enabled false will disable the test test will not run, enabled true make it active
	@Test(priority = 2, enabled = false)
	public void test2() {
		System.out.println("test2");
	}
	//setting invocation count will execute the test based on the count given , here 3 times
	@Test(priority = 0,invocationCount = 3, groups = {"smoke"})
	public void test3() {
		System.out.println("test3");
	}
	
	//depends on methods will connect one method to another only if the method which it depends run Successful the dependent method also runs
	@Test(priority = 1, dependsOnMethods = {"test3"}, groups = {"smoke","sanity"})
	public void test4() {
		System.out.println("test4");
	}
	
	@AfterMethod
	public void afterMethod() {
		System.out.println("afterMethod");
	}
	
	@AfterTest
	public void afterTest() {
		System.out.println("afterTest");
	}
	
}
