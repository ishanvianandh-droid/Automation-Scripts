package webElement_Methods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttribute {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		//capture all the links
	 List<WebElement> links = driver.findElements(By.tagName("a"));
	 //count the links
		System.out.println(links.size());
		Thread.sleep(3000);
		//capture the names
		for(WebElement names:links) {
			System.out.println(names.getText());
			//capture the url of link
			System.out.println(names.getAttribute("href"));
		}
		
        Thread.sleep(6000);
        driver.quit();
		
	}

}
