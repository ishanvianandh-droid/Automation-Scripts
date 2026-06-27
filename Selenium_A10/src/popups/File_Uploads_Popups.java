package popups;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class File_Uploads_Popups {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/formValidation?sublist=0");
		
		//1-->Store file path
		File f=new File("C://Users//A.Ishanvi//OneDrive//Desktop//resume");
		String abs = f.getAbsolutePath();
		//2-->Inspect and pass filepath in sendkeys
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys(abs);

	}

}
