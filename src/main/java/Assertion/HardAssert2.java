package Assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNull;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssert2 
{
	public static WebDriver driver=null;
	@Test
	public void main() throws InterruptedException
	{
		assertNull(driver,"it dosent contain null ");
		System.out.println("it contain null ");
		
		String expected_url="https://demowebshop.tricentis.com/";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		String actul_url =driver.getCurrentUrl();
		assertEquals(actul_url, expected_url);
		System.out.println("i am in dws");
		
		WebElement excelent =driver.findElement(By.id("pollanswers-1"));
		excelent.click();
		assertEquals(excelent.isSelected(), "Excelent radio buttom is selected");
		System.out.println("Excelent radio button is not selected");
	}

}
