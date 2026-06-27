package takesScreenshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotofWeboage {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		//to take Sceenshot
		//1--->Typecasting
		TakesScreenshot ts=(TakesScreenshot) driver;
		//2--->Call the method
		File temp = ts.getScreenshotAs(OutputType.FILE);
		//3--->create an object of file to store in permanent location
		File perm=new File("./screenshots/img.png");
		//4--->copy to that location
		FileHandler.copy(temp, perm);
		
		

	}

	
}
