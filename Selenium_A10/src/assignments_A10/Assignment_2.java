package assignments_A10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_2 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/register");
		driver.findElement(By.id("gender-female")).click();
		driver.findElement(By.id("FirstName")).sendKeys("A");
		driver.findElement(By.id("LastName")).sendKeys("Ishanvi");
		driver.findElement(By.id("Email")).sendKeys("aishanvi@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Isha@123");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Isha@123");
		driver.findElement(By.cssSelector("input[value='Register']")).click();
	}

	}


