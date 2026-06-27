package assignments_A10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_8 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://blazedemo.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		//driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
		driver.findElement(By.xpath("//div[@class='container']/descendant::input")).click();
		WebElement price = driver.findElement(By.xpath("//td[text()='Aer Lingus']/following-sibling::td[contains(text(),'$')]"));
		System.out.println(price.getText());
		driver.findElement(By.xpath("(//td[text()='Aer Lingus']/preceding-sibling::td)[1]")).click();
		driver.findElement(By.xpath("//input[@id='inputName']")).sendKeys("Ishanvi");
		driver.findElement(By.xpath("//input[@id='address']")).sendKeys("Bangalore");
		driver.findElement(By.xpath("//input[@id='city']")).sendKeys("bengaluru");
		driver.findElement(By.xpath("//input[@id='zipCode']")).sendKeys("560078");
		driver.findElement(By.xpath("//input[@id='creditCardNumber']")).sendKeys("123456789");
		driver.findElement(By.xpath("//input[@id='nameOnCard']")).sendKeys("A ISHANVI");
		driver.findElement(By.xpath("//input[@id='rememberMe']")).click();
		driver.findElement(By.xpath("//input[@id='rememberMe']/../..//input[@value='Purchase Flight']")).click();
		driver.quit();

	}

}
