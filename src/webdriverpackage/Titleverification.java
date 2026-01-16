package webdriverpackage;

import org.openqa.selenium.chrome.ChromeDriver;

public class Titleverification {

	public static void main(String[] args) {
		ChromeDriver driver  = new ChromeDriver();
		//URL loading
		driver.get("https://www.google.com/");
		String expectedTitle = "Google";
		//method to find title of the URL
		String actualTitle = driver.getTitle();
		if(expectedTitle.equals(actualTitle)) {
			System.out.println("Test pass");
		}else {
			System.out.println("Test failed");
		}
		//method to close all windows or entire browser
	    driver.quit();
		//method to close current window
		driver.close();
	}

}
