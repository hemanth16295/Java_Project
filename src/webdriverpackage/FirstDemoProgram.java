package webdriverpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

//automation

public class FirstDemoProgram {

	public static void main(String[] args) {
		//CHROME driver used for opening URL in CHROME browser 
		ChromeDriver driver = new ChromeDriver(); //create object for CHROME driver 
		driver.get("https://www.linkedin.com/in/hemanthramesh/"); //open call
	}

}
