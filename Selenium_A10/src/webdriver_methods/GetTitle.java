package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTitle {
 public static void main(String[] args) {
	
	 WebDriver driver=new ChromeDriver();
	 driver.get("https://www.instagram.com/");
	 //to get title of application Instagram
	 String title = driver.getTitle();
	 System.out.println(title);
	 //to verify if the title is copied or not 
	 if(title.equals("Instagram")) {
		 System.out.println("login page is displayed");
	 }
	 else {
		 System.out.println("login page is not displayed");
	 }
}
}
