package webdriver_methods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToUsingBreak {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shoppersstack.com/products_page/116");
		Thread.sleep(30000);
		driver.findElement(By.id("compare")).click();
		Set<String> allwin = driver.getWindowHandles();
		for(String id:allwin) {
			driver.switchTo().window(id);
			String url = driver.getCurrentUrl();
			if(url.equals("https://www.flipkart.com/")) {
				break;
			}
		}
		driver.manage().window().maximize();
		Thread.sleep(30000);
		driver.manage().window().maximize();
		Thread.sleep(30000);
		driver.manage().window().maximize();
		Thread.sleep(30000);
		driver.quit();

	}

}
