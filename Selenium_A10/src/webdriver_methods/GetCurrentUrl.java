package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCurrentUrl {
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.instagram.com/");
		//to get current url and used for verification purpose
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
		
		//TO check if the url is copied or not use if else block
		if(url.equals("https://www.instagram.com/")) {
			System.out.println("Welcome page is displayed");
			
		}else {
			System.out.println("Welcome pageis not displayed");
		}
		
	
	}

}
