package practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment123 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		driver.get("https://www.shoppersstack.com/");
		driver.findElement(By.xpath("(//span[text()='APPLE'])[2]")).click();
		driver.findElement(By.xpath("//input[@id='Check Delivery']")).sendKeys("560078",Keys.ENTER);
		WebElement errormsg = driver.findElement(By.xpath("//p[@id='Check Delivery-helper-text']"));
		System.out.println(errormsg.getText());
		/*String property = driver.findElement(By.xpath("//p[@id='Check Delivery-helper-text']")).getCssValue("color");
		System.out.println(property);*/
        driver.quit();
	}

}
