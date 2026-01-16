package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Loginredirectcheck {
	ChromeDriver driver;
	
	@Before
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws InterruptedException {
		WebElement userName = driver.findElement(By.xpath("//input[@id='ulogin']"));
		userName.sendKeys("hemanth16295@gmail.com");
		
		
		WebElement password = driver.findElement(By.xpath("//input[@id='upass']"));
		password.sendKeys("abcd@1234");
		
		WebElement loginButton = driver.findElement(By.xpath("//input[@id='sub_logbtn']"));
		loginButton.click();
		
		String expectedUrl = "https://keralaproperty.in/member/myhome/";
		Thread.sleep(3000);
        String actualUrl = driver.getCurrentUrl();
		if(expectedUrl.equals(actualUrl)){
			System.out.println("Login redirection to home page success");
		}else {
			System.out.println("Login redirection not success");
		}
	}
}
