package ProjectObjectModule;

import org.testng.annotations.Test;

import crm.pom.Admin;

public class AdminPage extends HRMBase
{
	@Test
	public void admin() {
		precondition();
		login();
		Admin ad=new Admin(driver);
		ad.getAdmin().click();
	}


}
