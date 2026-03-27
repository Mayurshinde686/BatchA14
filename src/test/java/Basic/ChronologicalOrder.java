package Basic;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ChronologicalOrder 
{
	
	
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("BeforeMethod ");
	}
	@BeforeClass
	public void beforeClass()
	{
		System.out.println("BeforeClass ");
	}
	@BeforeTest
	public void beforeTest()
	{
		System.out.println("BeforeTest ");
	}
	@BeforeSuite
	public void beforeSuit()
	{
		System.out.println("BeforeSuite ");
	}
	
	
	@AfterSuite
	public void afterSuite()
	{
		System.out.println("afterSuite ");
	}
	@AfterMethod
	public void AfterMethod()
	{
		System.out.println("afterMethod ");
	}
	@AfterClass
	public void AfterClass()
	{
		System.out.println("afterClass ");
	}
	@AfterTest
	public void afterTest()
	{
		System.out.println("afterTest ");
	}
	
	
	@Test
	public void test1() 
	{
		System.out.println("test1");
		
	}
	@Test
	public void test2() {
		System.out.println("Test2");
	}
	@Test
	public void test3()
	{
		System.out.println("Test3");
		
	}

}
