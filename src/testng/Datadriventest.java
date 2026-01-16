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

public class Datadriventest {
	
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com//");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws IOException, InterruptedException {
		//copy file location
		FileInputStream file = new FileInputStream("D:\\DataDrivenTestFolder\\DataDrivenTest.xlsx");
		//as excel file 
		XSSFWorkbook wb = new XSSFWorkbook(file);
		//excel sheet
		XSSFSheet sh = wb.getSheet("Sheet1");
		//row count
		int rowCount = sh.getLastRowNum();
		
		//for loop to iterate each row column
		for(int i=1;i<=rowCount;i++) {
			String username = sh.getRow(i).getCell(0).getStringCellValue();
			String password = sh.getRow(i).getCell(1).getStringCellValue();
			driver.findElement(By.name("email")).clear();
			driver.findElement(By.name("email")).sendKeys(username);
			driver.findElement(By.name("pass")).clear();
			driver.findElement(By.name("pass")).sendKeys(password);
			driver.findElement(By.name("login")).click();
			Thread.sleep(5000);
		}
	}
	
}
