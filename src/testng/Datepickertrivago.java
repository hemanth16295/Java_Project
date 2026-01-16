package testng;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepickertrivago {

    WebDriver driver;

    @BeforeTest
    public void beforeTest() {
        driver = new ChromeDriver();
        driver.get("https://www.trivago.in/");
        driver.manage().window().maximize();
    }

    @Test
    public void test() {
    	
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    	WebElement calendarBtn = driver.findElement(By.xpath("//button[@data-testid='search-form-calendar']"));
        calendarBtn.click();
        // check in
        selectDate("2026-02-14");
        // check out
        selectDate("2026-02-18");
    }

    public void selectDate(String expectedDate) {

        while (true) {
            // Get all visible dates
            List<WebElement> dates = driver.findElements(By.xpath("//time[@datetime]"));
            for (WebElement date : dates) {
                if (date.getAttribute("datetime").equals(expectedDate)) {
                    date.click();
                    return;
                }
            }
            // Click Next Month
            WebElement nextBtn = driver.findElement(By.xpath("//button[@aria-label='Next month']"));
            nextBtn.click();
        }
    }
}
