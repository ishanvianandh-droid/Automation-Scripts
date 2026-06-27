package webdriver_methods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandles {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shoppersstack.com/products_page/56");
		Thread.sleep(30000);
		driver.findElement(By.id("compare")).click();
	    Set<String> winIds = driver.getWindowHandles();
	    for(String id:winIds) {
	    System.out.println(id);
	    }
       driver.quit();
}
}
