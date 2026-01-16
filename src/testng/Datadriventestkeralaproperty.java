package testng;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriventestkeralaproperty {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws IOException {
		FileInputStream file = new FileInputStream("D:\\DataDrivenTestFolder\\DataDrivenTest.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(file);
		XSSFSheet sh = wb.getSheet("Sheet1");
		int rowCount = sh.getLastRowNum();
		for(int i=1;i<=rowCount;i++) {
			String username = sh.getRow(i).getCell(0).getStringCellValue();
			String password = sh.getRow(i).getCell(1).getStringCellValue();
			driver.findElement(By.id("ulogin")).clear();
			driver.findElement(By.id("ulogin")).sendKeys(username);
			driver.findElement(By.id("upass")).clear();
			driver.findElement(By.id("upass")).sendKeys(password);
			driver.findElement(By.id("sub_logbtn")).click();
		}
	}
}
