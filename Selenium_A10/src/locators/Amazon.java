package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.amazon.in/");
	Thread.sleep(20000);
	List<WebElement> allImages = driver.findElements(By.tagName("img"));
	List<WebElement> allLinks = driver.findElements(By.tagName("a"));
	System.out.println(allLinks.size());
	System.out.println(allImages.size());
	for(WebElement ele:allLinks) {
		String names = ele.getText();
		System.out.println(names);
	}
	Thread.sleep(20000);
	driver.close();
}
}
