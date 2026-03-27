package ProjectObjectModule;

import org.testng.annotations.Test;

import crm.pom.Pim;

public class PIMPage extends HRMBase
{
	@Test
	public void pimModule() {
		precondition();
		login();
		Pim p=new Pim(driver);
		p.getPim().click();
	}

}
