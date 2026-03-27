package com.selenium.BaseClass;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class DwsLogin 
{
	
	protected WebDriver driver;

	@BeforeClass
	public void preCondition() throws InterruptedException
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.navigate().to("https://demowebshop.tricentis.com/");
		
	}
	@BeforeMethod
	public void login()
	{
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("mayurs8261@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Mayur@82");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
//		driver.findElement(By.xpath("input[@=type='submit']")).click();
		
	}
	@AfterMethod
	public void logout() 
	{
		driver.findElement(By.linkText("Log out")).click();
		
	}
	
	@AfterClass
	public void postCondition() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();
	}


}
