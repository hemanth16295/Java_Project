package testng;

import java.awt.List;
import java.time.Duration;
import java.util.Iterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepicker {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		WebElement datePicker = driver.findElement(By.id("datepicker1"));
		datePicker.click();
		//calling custom method passing parameters
		datePickerMethod("February 2026","14");
	}

	private void datePickerMethod(String expmonth, String expdate) {
		while(true) {
			WebElement month = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div"));
			String actualMonth = month.getText();
			if(actualMonth.equals(expmonth)) {
				break;
			}else {
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]")).click();
				//*[@id="ui-datepicker-div"]/div/div
			}
			java.util.List<WebElement> dates = driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
			
			for(WebElement d:dates) {
				String dateText = d.getText();
				if(dateText.equals(expdate)) {
					d.click();
					break;
				}
			}
		}
	}
	
}
