package webdriverpackage;

import org.openqa.selenium.chrome.ChromeDriver;

public class Pagesource {

	public static void main(String[] args) {
		ChromeDriver driver  = new ChromeDriver();
		//URL loading
		driver.get("https://www.google.com/");
		//method to find title of the URL
		String pageSource = driver.getPageSource();
		if(pageSource.contains("Gmail")){
			System.out.println("Contains");
		}else {
			System.out.println("Not Contains");
		}
		//method to close all windows or entire browser
	    //driver.quit();
		//method to close current window
		//driver.close();
	}

}
