package assignments_A10;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_5 {

	public static void main(String[] args)  {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hdfc.bank.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		//driver.findElement(By.xpath("(//button[text()='Login'])[2]")).click();
		driver.findElement(By.xpath("//button[@aria-label='Login']")).click();
		
		driver.findElement(By.xpath("(//span[text()='NetBanking'])[1]")).click();
		//to switch the control to new window
		Set<String> allIds = driver.getWindowHandles();
		for(String id:allIds) {
			
			driver.switchTo().window(id);
		}
			    driver.findElement(By.id("username")).sendKeys("Hdfc123isha");
				driver.findElement(By.xpath("//input[@id='password']")).sendKeys("isha1234");
				driver.findElement(By.xpath("//input[@value='Login']")).submit();
				driver.findElement(By.partialLinkText("Close")).click();
				driver.quit();
			
			
		}
		

	}


