package Basic;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class OrangeHrm extends BaseClass
{

	
	
	@Test(priority = 0)
	public void assignLeave()
	{
		
		driver.findElement(By.xpath("//button[@title='Assign Leave']")).click();
		System.out.println("The Assign Leave button is enable");
		driver.findElement(By.className("oxd-userdropdown-tab")).click();
		driver.findElement(By.linkText("Logout")).click();
	}
	@Test(priority = 1)
	public void leaveList()
	{
		driver.findElement(By.xpath("//button[@title='Leave List']")).click();
		System.out.println("The Leave List button is enable");
		driver.findElement(By.className("oxd-userdropdown-tab")).click();
		driver.findElement(By.linkText("Logout")).click();
	}
	@Test(priority = 2)
	public void timeSheets()
	{
		driver.findElement(By.xpath("//button[@title='Timesheets']")).click();
		System.out.println("The Timesheets button is enable");
		driver.findElement(By.className("oxd-userdropdown-tab")).click();
		driver.findElement(By.linkText("Logout")).click();
	}
	@Test(priority = 3)
	public void applyLeave()
	{
		driver.findElement(By.xpath("//button[@title='Apply Leave']")).click();
		System.out.println("The Apply Leave button is enable");
		driver.findElement(By.className("oxd-userdropdown-tab")).click();
		driver.findElement(By.linkText("Logout")).click();
	}
	@Test(priority = 4)
	public void myLeave()
	{
		driver.findElement(By.xpath("//button[@title='My Leave']")).click();
		System.out.println("The My Leave button is enable");
		driver.findElement(By.className("oxd-userdropdown-tab")).click();
		driver.findElement(By.linkText("Logout")).click();
	}
	@Test(priority = 5)
	public void myTimeSheet()
	{
		driver.findElement(By.xpath("//button[@title='My Timesheet']")).click();
		System.out.println("The My Timesheet button is enable");
		driver.findElement(By.className("oxd-userdropdown-tab")).click();
		driver.findElement(By.linkText("Logout")).click();
	}
	
	
	
}
