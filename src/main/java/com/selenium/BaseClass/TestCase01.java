package com.selenium.BaseClass;

import java.sql.ClientInfoStatus;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TestCase01 extends DwsLogin

{
	@Test
	public void Tc_01()
	{
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		
	}

}
