package assignments_A10;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_4 {

	public static void main(String[] args) throws InterruptedException  {
	 WebDriver driver=new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	 //to open an application
	 driver.get("https://demowebshop.tricentis.com/");
	 //to click on facebook like using xpathbytext 
	 driver.findElement(By.xpath("//a[text()='Facebook']")).click();
	 Set<String> allwinds = driver.getWindowHandles();
	 for(String id:allwinds) {
		 driver.switchTo().window(id);
		String url = driver.getCurrentUrl();
		 if(url.equals("https://www.facebook.com/nopCommerce")) {
			 Thread.sleep(3000);
			 driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("isha@gmail.com");
			 driver.findElement(By.xpath("(//input[@name='pass'])[2]")).sendKeys("Isha@123");
			 driver.findElement(By.xpath("(//span[text()='Log in'])[3]")).click();
		 }
	 }
	

	}

}
