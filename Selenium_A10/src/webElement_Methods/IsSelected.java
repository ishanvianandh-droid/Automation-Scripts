package webElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelected {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		boolean res = driver.findElement(By.xpath("//strong[text()='Community poll']/../..//ul[@class='poll-options']")).isSelected();
		System.out.println(res);
		System.out.println("---------------");
		Thread.sleep(2000);
		 driver.findElement(By.xpath("(//strong[text()='Community poll']/../..//input[@type='radio'])[2]")).click();
		boolean res1 = driver.findElement(By.xpath("(//strong[text()='Community poll']/../..//input[@type='radio'])[2]")).isSelected();
		System.out.println(res1);
		Thread.sleep(4000);
		driver.quit();
		
	}

}
