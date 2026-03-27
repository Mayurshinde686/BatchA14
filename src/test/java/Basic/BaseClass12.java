package Basic;

import java.security.PublicKey;
import java.time.Duration;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass12 
{
	WebDriver driver;

	@BeforeMethod
	public void preCondition() throws InterruptedException
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.navigate().to("https://demowebshop.tricentis.com/");
		
	}
	public void login()
	{
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("mayurs8261@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Mayur@82");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
//		driver.findElement(By.xpath("input[@=type='submit']")).click();
		
	}
	public void logout() 
	{
		driver.findElement(By.linkText("Log out")).click();
		
	}
	
	@AfterMethod
	public void postCondition() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();
	}

}
