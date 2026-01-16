package practicetestng;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testngstructurepractice {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		System.out.println("beforeTest");
	}
	
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("beforeMethod");
	}
	
	@Test(priority = 1,invocationCount = 2, groups = {"smoke"})
	public void test1() {
		System.out.println("test1");
	}
	
	@Test(priority = 2,enabled = false,dependsOnMethods = {"test1"})
	public void test2() {
		System.out.println("test2");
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
