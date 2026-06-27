package pom;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test_Script_Loginpage {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("./Testdata/commandata.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String url = prop.getProperty("url");
		String mail = prop.getProperty("Email");
		String pwd = prop.getProperty("Password");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(url);
		
		//create an object of Welcome page as we need to access the login link
		WelcomePage wp=new WelcomePage(driver);
		wp.getLoginlink().click();
		
		//create an object of login page as we need to enter data there
		 LoginPage lp=new LoginPage(driver);
		 lp.getMail().sendKeys(mail);
		 lp.getPsswd().sendKeys(pwd);
		 lp.getLoginbttn().click();
		 

	}

}
