package webdriver_methods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchTo {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.shoppersstack.com/products_page/116");
	Thread.sleep(30000);
	driver.findElement(By.id("compare")).click();
	
	//Capture all window ids
	Set<String> allwinds = driver.getWindowHandles();
    
	//iterate each ids
	for(String id:allwinds) {
	//switch to the windows by capturing the particular
		driver.switchTo().window(id);
		String url = driver.getCurrentUrl();
		if(url.equals("https://www.amazon.com/")) {
			driver.manage().window().maximize();
		}else if(url.equals("https://www.flipkart.com/")) {
			driver.manage().window().maximize();
		}else if(url.equals("https://www.ebay.com/")) {
			driver.close();
		}
	}
	}

}
