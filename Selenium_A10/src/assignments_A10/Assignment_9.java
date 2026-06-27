package assignments_A10;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_9 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));		
		driver.get("https://in.pinterest.com/");
		//to count the images
		List<WebElement> images = driver.findElements(By.tagName("img"));
		System.out.println(images.size());
		for(WebElement imgs:images) {
			System.out.println(imgs.getAttribute("src"));
		}
		
       Thread.sleep(6000);
       driver.quit();
	}

}
