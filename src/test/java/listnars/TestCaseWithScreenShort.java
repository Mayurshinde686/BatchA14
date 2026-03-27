package listnars;

import static org.testng.Assert.fail;
import org.testng.annotations.Test;
import Assertion.BaseClass;

public class TestCaseWithScreenShort extends BaseClass
{
	 @Test(priority = 0)
	 public void main1() {
	   System.out.println("I am Main1");
	 }
	   @Test(priority = 1)
	 public void main2() {
	   System.out.println("I am Main2");
	   fail();
	 }
	   @Test(priority = 2,dependsOnMethods = "main2")
	 public void main3() {
	   System.out.println("I am Main1");
	 }
}
