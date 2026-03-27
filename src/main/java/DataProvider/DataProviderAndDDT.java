package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;

public class DataProviderAndDDT 
{
	@DataProvider(name = "dwslogin")
	public Object[][] sender() throws InterruptedException,IOException
	{
		Object[][]obj=new Object[3][2];
		FileInputStream fls=new FileInputStream("D:\\\\New folder\\\\Book1.xlsx");
		Workbook wb=WorkbookFactory.create(fls);
		Sheet sh=wb.getSheet("Sheet1");
		obj[0][0]=sh.getRow(0).getCell(0).toString();
		obj[0][0]=sh.getRow(0).getCell(1).toString();
		obj[0][0]=sh.getRow(1).getCell(0).toString();
		obj[0][0]=sh.getRow(1).getCell(1).toString();
		obj[0][0]=sh.getRow(2).getCell(0).toString();
		obj[0][0]=sh.getRow(2).getCell(1).toString();
		
		return obj;
		
		
	}
	public void reciever(String username,String password) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
//		driver.findElement(By.className("ioc-login")).click();
		
		
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys(username);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		
		Thread.sleep(2000);
		driver.close();
	}

}
