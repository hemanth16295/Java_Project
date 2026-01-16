package practicetestng;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Practice4 {
WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws IOException {
		FileInputStream filePath = new FileInputStream("D:\\\\DataDrivenTestFolder\\\\DataDrivenTest.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(filePath);
		XSSFSheet ws = wb.getSheet("Sheet1");
		int rowCount = ws.getFirstRowNum();
	}
}
