package crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class login 
{
	@FindBy(name = "username")
	private WebElement username;
	@FindBy(css ="input[type='password']" )
	private WebElement password;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement login_button;
	public login(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getUsername() {
		return this.username;
	}
	public WebElement getPassword() {
		return this.password;
	}
	public WebElement getLoginButton() {
		return this.login_button;
	}

}

