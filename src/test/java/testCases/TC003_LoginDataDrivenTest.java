package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDataDrivenTest extends BaseClass {

	//We specified : dataProviderClass = DataProviders.class because DataProviders is present in different package
	@Test(dataProvider="LoginData", dataProviderClass = DataProviders.class, groups="DataDriven")
	public void verify_LoginDDT(String email, String pswd, String res) {
		
		logger.info("**** Starting Data Driver Login Test ****");
		try {
			//Home Page
			HomePage hp = new HomePage(driver);
			hp.linkMyAccount();
			hp.clickLogin();
			
			//Login Page
			LoginPage lp = new LoginPage(driver);
			lp.setEmail(email);
			lp.setPassword(pswd);
			lp.clickLogin();
			
			//My Account Page
			MyAccountPage obj = new MyAccountPage(driver);
			boolean targetPage = obj.isMyAccountPageExists();
			
	/*
	 * Data is Valid -->Login success --> test pass --> log out
	 * Data is Valid --> Login Failed --> test fail --> log out
	 * Data is invalid --> Login success --> test fail --> log out
	 * Data is invalid --> Login fail --> test success --> log out*/
			
			
			if(res.equalsIgnoreCase("Valid")) {
				if(targetPage) {
					Assert.assertTrue(true);
					obj.clickLogOut();
				}
				else {
					Assert.assertTrue(false);
				}
			}
			
			if(res.equalsIgnoreCase("Invalid")) {
				if(targetPage) {
					obj.clickLogOut();
					Assert.assertTrue(false);
				}
				else {
					Assert.assertTrue(true);
				}
			}
		}
		catch(Exception e) {
			Assert.fail();
		}
	}
}
