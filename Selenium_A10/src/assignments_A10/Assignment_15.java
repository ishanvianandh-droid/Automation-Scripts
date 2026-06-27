package assignments_A10;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Assignment_15 {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("./Testdata/Fresherdata.properties");
         
		Properties prop=new Properties();
		
		prop.load(fis);
		String url = prop.getProperty("Url");
		String name = prop.getProperty("Name");
		String mail = prop.getProperty("Email");
		String phno = prop.getProperty("Mobile");
		//String dob = prop.getProperty("Age");
		
		//testscipt
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	        
	    driver.get(url);
	    //inspect the element and send non hardcoded data
	    driver.findElement(By.id("firstname")).sendKeys(name);
	    driver.findElement(By.id("email")).sendKeys(mail);
	    driver.findElement(By.id("mobile")).sendKeys(phno);
	    //driver.findElement(By.xpath("(//div[@class='datepicker dropdown-menu']//td)[17]")).click();
	    //driver.findElement(By.xpath("(//div[@class='datepicker dropdown-menu']//td)[17]")).click();
	  //1-->Store file path
	  		File f=new File("‪‪‪‪C:\\Users\\A.Ishanvi\\OneDrive\\Desktop\\ishanvi aadhar.pdf");
	  		String abs = f.getAbsolutePath();
	  		//2-->Inspect and pass filepath in sendkeys
	  		driver.findElement(By.xpath("//input[@type='file']")).sendKeys(abs);
	    
	    
		
	}

}
