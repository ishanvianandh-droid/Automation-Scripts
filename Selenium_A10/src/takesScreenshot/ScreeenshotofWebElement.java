package takesScreenshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreeenshotofWebElement {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		//to take Screenshot of WebElement
		//1--->Inspect the WebElement[write xpath]
		WebElement ele=driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']"));
		//2--->call the method
		File temp = ele.getScreenshotAs(OutputType.FILE);
		//3--->to create permanant location by creating object of file
		File perm=new File("./screenshots/img1.png");
		FileHandler.copy(temp, perm);

	}

}
