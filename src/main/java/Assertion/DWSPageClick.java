//open the browser 
//maximize 
//enter into dws
//perform login
//click excelent button 
//good poor  vary bad button 
//check whether all the all the radio button is clickables
//logout
//after logout close browser

package Assertion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class DWSPageClick extends BaseClass
{
	@Test
	public void main() throws InterruptedException
	{
		preCondition();
		login();
//		WebElement excelent 
		WebElement excelent =driver.findElement(By.id("pollanswers-1"));
		excelent.click();
		Thread.sleep(2000);
		WebElement excelent2 =driver.findElement(By.id("pollanswers-2"));
		excelent.click();
		
		logout();
		postCondition();
		
	}
	

}
