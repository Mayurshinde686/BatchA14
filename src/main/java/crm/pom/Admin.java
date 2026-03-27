package crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin 
{
	@FindBy(xpath = "(//a[@class='oxd-main-menu-item'])[1]")
	private  WebElement admin;
	public Admin(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getAdmin() {
		return this.admin;
	}

}
