package dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectDropdown {

	public static void main(String[] args) throws InterruptedException  {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//driver.get("file:///C:/Users/A.Ishanvi/OneDrive/Desktop/Multiselect.html");
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		//1-->inspect that dropdown
		WebElement dropdown2=driver.findElement(By.id("select-multiple-native"));
		//2-->Create object of select class
		Select sel=new Select(dropdown2);
		//3-->Access the Methods
		sel.selectByValue("Mens Cotton Jacket");
		sel.selectByVisibleText("Mens Casual Slim Fit...");
		sel.selectByIndex(5);
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		//to Check whether the dropdown is multiple or not
		boolean status = sel.isMultiple();
		System.out.println(status);
		/*Thread.sleep(2000);
		 sel.deselectByValue("Mens Cotton Jacket");
		 sel.deselectByVisibleText("Mens Casual Slim Fit...");
		 sel.deselectByIndex(5);*/
		//to capture all options
         List<WebElement> option = sel.getOptions();
         for(WebElement op:option) {
        	 System.out.println(op.getText());
         }
        /* //to cature FirstSelectedOption()
         WebElement option1 = sel.getFirstSelectedOption();
         
        	 System.out.println(option1.getText());*/
        //to capture AllSelectedOptions()
        	 List<WebElement> option2 = sel.getAllSelectedOptions();
             for(WebElement op1:option2) {
            	 System.out.println(op1.getText());
             }
    
	}

}
