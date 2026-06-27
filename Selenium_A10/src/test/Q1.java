package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		String url = driver.getCurrentUrl();
		System.out.println("url");
		if(url.equals("https://www.amazon.in/")) {
			System.out.println("Welcome page is displayed");
		}else {
			System.out.println("Welcome page is not displayed");
		}
		Thread.sleep(5000);
		driver.navigate().to("https://www.facebook.com/");
		String code = driver.getPageSource();
		System.out.println(code);
	}

}
