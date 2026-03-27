package Assertion;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class soft 
{
	public static WebDriver driver=null;
	@Test
	public void main() throws InterruptedException
	{
		SoftAssert soft =new SoftAssert();
		soft.assertNull(driver,"it dosent contain null ");
		System.out.println("it contain null ");
		String expected_url="https://demowebshop.tricentis.com/";
		WebDriver driver=new ChromeDriver();
		soft.assertNull(driver, "contains null");
		System.out.println();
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
		soft.assertAll();
	}

}


//open the browser 
//maximize 
//enter into dws
//perform login
//click excelent button 
//good poor  vary bad button 
//check whether all the all the radio button is clickables
//logout
//after logout close browser


//open the browser 
//maximize 
//enter into dws
//perform login
//click on digital download page
// add all the product to the shopping cart 
// AfterClass added
// remove only the product having higest price
//varify the product is successfully removed from the shopping cart


//open the browser 
//maximize 
//enter into dws
//perform login
//add 25$ gift cart 
//which is present in home page 
//
//varify whether the product is successfully added the shopping cart 
//remove gift cart from shopping cart
//logout 
//close


//open the browser 
//maximize 
//enter into dws
//perform login
//click on the gift cart product page 
//all the gift cart to the shopping cart 
//after adding 
//whether all product gift cart added inside shopping cart or not 
//remove all the gift cart 
//logout 
//close 


