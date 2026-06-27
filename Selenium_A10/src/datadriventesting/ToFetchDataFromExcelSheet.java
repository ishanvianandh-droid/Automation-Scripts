package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToFetchDataFromExcelSheet {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./Testdata/TestScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		String value1 = wb.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
		System.out.println(value1);
	    
	    FileInputStream fis1=new FileInputStream("./Testdata/commandata.properties");
		Properties prop=new Properties();
		prop.load(fis1);
		String url = prop.getProperty("url");
		
		WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        
        driver.get(url);
        WebElement button = driver.findElement(By.xpath("//input[@value='Search']"));
	    button.click();
	    button.sendKeys(value1);
		
		

	}

}
