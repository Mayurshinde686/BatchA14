package crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pim 
{
	@FindBy(xpath = "(//a[@class='oxd-main-menu-item'])[2]")
	private WebElement pimItem;
	public WebElement getPim() {
		return pimItem;
	}
	public Pim(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

}
