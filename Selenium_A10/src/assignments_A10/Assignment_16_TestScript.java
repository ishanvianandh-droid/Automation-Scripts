package assignments_A10;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Properties;
//import java.util.logging.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pom.RegisterPage;
import pom.WelcomePage;

public class Assignment_16_TestScript {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("./Testdata/Register.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String url = prop.getProperty("url");
		String ftf = prop.getProperty("FirstName");
		String ltf = prop.getProperty("LastName");
		String mail = prop.getProperty("Email");
		String pwd = prop.getProperty("Password");
		String cpwd = prop.getProperty("ConfirmPassword");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String time = LocalDateTime.now().toString().replace(":", "-");
		driver.get(url);
		
		//to click on register from welcome page create an object of it 
		WelcomePage wp=new WelcomePage(driver);
		//call the getter method stored in it
		wp.getReglink().click();
		
		//to enter the details in register page create an object of it
		RegisterPage rp=new RegisterPage(driver);
		rp.getRadiobttn().click();
		rp.getFnametf().sendKeys(ftf);
		rp.getLnametf().sendKeys(ltf);
		rp.getEmail().sendKeys(mail);
		rp.getUrpasswd().sendKeys(pwd);
		rp.getConfpasswd().sendKeys(cpwd);
		rp.getRegbttn().click();
		
		//to take screenshot
		TakesScreenshot ts=(TakesScreenshot)driver;
		File temp=ts.getScreenshotAs(OutputType.FILE);
		File perm=new File("./screenshots"+time+".png");
		org.openqa.selenium.io.FileHandler.copy(temp, perm);
	
		
		

	}

}
