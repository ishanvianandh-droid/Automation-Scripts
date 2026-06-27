package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_7hz2t19t5c_e&adgrpid=155259815513&hvpone=&hvptwo=&hvadid=808942225170&hvpos=&hvnetw=g&hvrand=6024514757415968090&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9062011&hvtargid=kwd-10573980&hydadcr=14453_2459472&gad_source=1");
	    driver.manage().window().maximize();
	    Thread.sleep(5000);
	    driver.manage().window().minimize();
	    Thread.sleep(5000);
	    driver.manage().window().fullscreen();
	    
	}
	
	

}
