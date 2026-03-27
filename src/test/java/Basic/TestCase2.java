package Basic;

import java.awt.Window;
import java.sql.Driver;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class TestCase2 extends BaseClass12
{
	@Test
	public void socialMedia() throws InterruptedException
	{
		String url =driver.getCurrentUrl();
		
		login();
		

		String parentHandle =driver.getWindowHandle();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		Actions act=new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Facebook']")));
		driver.findElement(By.xpath("//a[text()='Facebook']")).click();
		
		Set<String> allHandles =driver.getWindowHandles();
		
		for(String str : allHandles)
		{
			driver.switchTo().window(str);
		}
		
//		String a = driver.getWindowHandle();
//		driver.switchTo().window(a);

		driver.findElement(By.xpath("//span[text()='Create new account']")).click();
		
		
		
		driver.findElement(By.xpath("//input[@id='_R_1cl2p4jikacppb6amH1_']")).sendKeys("Mayur");
		
//		driver.findElement(By.id("_R_1cl2p4jikacppb6amH1_")).sendKeys("Mayur");
//		driver.findElement(By.id("_R_1kl2p4jikacppb6amH1_")).sendKeys("Shinde");
//		driver.findElement(By.xpath("//input[@name='birthday_year']")).click();
//		driver.findElement(By.cssSelector("#sex")).click();
//		driver.findElement(By.cssSelector(".email")).sendKeys("mayur8888@gmail.com");
//		driver.findElement(By.xpath("//input[@name='reg_email__']")).sendKeys("8261945772");
//		driver.findElement(By.xpath("//input[@name='reg_passwd__']")).sendKeys("mayur@123");
		
		
		

	}

}
