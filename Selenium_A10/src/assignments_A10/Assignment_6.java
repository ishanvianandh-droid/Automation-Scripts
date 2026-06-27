package assignments_A10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_6 {

	public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
	driver.get("https://www.shoppersstack.com/products_page/51");
	String text = driver.findElement(By.xpath("(//h4[text()='iphone']/../..//span[contains(text(),'₹')])[1]")).getText();
	System.out.println(text);
	driver.findElement(By.xpath("//h4[text()='iphone']/../..//button[@id='Add To Cart']")).click();
    driver.quit();
	}

}
