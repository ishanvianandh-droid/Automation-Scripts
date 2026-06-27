package webElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabled {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.instagram.com/accounts/login/?hl=en");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@type='password']/../../../../..//span[text()='Log in']")).click();
		boolean output = driver.findElement(By.xpath("//input[@type='password']/../../../../..//span[text()='Log in']")).isEnabled();
		System.out.println(output);
		

	}

}
