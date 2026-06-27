package webElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSize {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		//to print height and width of webelement
		Dimension size = driver.findElement(By.xpath("//input[@value='Search']")).getSize();
		System.out.println(size.getHeight());
		System.out.println(size.getWidth());
		Thread.sleep(2000);
		//to print color of that button
		String property = driver.findElement(By.xpath("//input[@value='Search']")).getCssValue("color");
		System.out.println(property);
		//to print location
		Point axis = driver.findElement(By.xpath("//input[@value='Search']")).getLocation();
		System.out.println("The x-axis coordinates are"+axis.getX());
		System.out.println(axis.getY());
		Thread.sleep(6000);
		driver.quit();
		//Or use Rect method to capture all

	}

}
