package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class To_Fetch_Data_From_PropertyFile {

	public static void main(String[] args) throws IOException {
		//create file location
		FileInputStream fis=new FileInputStream("./Testdata/commandata.properties");
		
		//file specific object
		Properties prop=new Properties();
		
		//load
		prop.load(fis);
		//get property
		String url = prop.getProperty("url");
		System.out.println(url);
		String mail = prop.getProperty("Email");
		System.out.println(mail);
		String pwd = prop.getProperty("Password");
        System.out.println(pwd);
        
        //TestScript
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        
        driver.get(url);
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys(mail);
        driver.findElement(By.id("Password")).sendKeys(pwd);
	}

}
