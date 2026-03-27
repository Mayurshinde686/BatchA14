package listnars;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import crm.pom.login;

public class Add_Admin 
{
	@Test
	public void main() throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("admin123");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//li[@class = 'oxd-main-menu-item-wrapper']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']")).click();
		Actions act=new Actions(driver);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("John");
		Thread.sleep(8000);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		
		driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[2]")).click();
		Thread.sleep(2000);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		
		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("vaibhavs");
		driver.findElement(By.xpath("//label[text()='Password']/following::input[@type='password'][1]")).sendKeys("vaibhav@123");
		driver.findElement(By.xpath("//label[text()='Confirm Password']/following::input[@type='password'][1]")).sendKeys("vaibhav@123");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")).click();
		
		
	}

}
