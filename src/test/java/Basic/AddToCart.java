package Basic;

import static org.testng.AssertJUnit.assertTrue;
import static org.testng.AssertJUnit.assertTrue;
import static org.testng.AssertJUnit.assertTrue;
import static org.testng.AssertJUnit.assertTrue;
import static org.testng.AssertJUnit.assertTrue;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import dev.failsafe.internal.util.Assert;
public class AddToCart extends BaseClass12
{
	@Test
	public void addGiftCard() throws InterruptedException {

	      
	        String url = driver.getCurrentUrl();

	        login();

	        Thread.sleep(2000);
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("window.scrollBy(0,500)");

	        Thread.sleep(2000);
	        
	        driver.findElement(By.linkText("$25 Virtual Gift Card")).click();

	        driver.findElement(By.id("giftcard_2_RecipientName"))
	                .sendKeys("Mayur");

	        driver.findElement(By.id("giftcard_2_RecipientEmail"))
	                .sendKeys("mayurs8261@gmail.com");

	        driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();

	        driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");
	        driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]")).click();
	        driver.findElement(By.linkText("Shopping cart")).click();
	        Thread.sleep(2000);
	        String product = driver.findElement(By.className("product-name")).getText();

	        logout();
	    }
}

