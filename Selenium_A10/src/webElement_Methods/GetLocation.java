package webElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetLocation {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		//to print location
				Point axis = driver.findElement(By.xpath("//input[@value='Search']")).getLocation();
				System.out.println("The x-axis coordinates are:"+axis.getX());
				System.out.println("The Y-axis co-ordinates are:"+axis.getY());
				Thread.sleep(6000);
				driver.quit();

	}

}
