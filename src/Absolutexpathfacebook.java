import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

//relative x path

public class Absolutexpathfacebook {
	ChromeDriver driver;
	
	@Before
	public void beforetest() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("hemanth16295@gmail.com");
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("qwerty@1234");
		driver.findElement(By.xpath("//button[@name='login']")).click();
	}
}
