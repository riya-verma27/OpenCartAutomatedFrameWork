package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{

	@Test(groups={"Sanity","Master"})
	public void verify_login() {
		logger.info("** Starting Login Test **");
		try {
			//Home Page
			HomePage hp = new HomePage(driver);
			hp.linkMyAccount();
			hp.clickLogin();
			
			//Login Page
			LoginPage lp = new LoginPage(driver);
			lp.setEmail(prop.getProperty("email"));
			lp.setPassword(prop.getProperty("password"));
			lp.clickLogin();
			
			//My Account Page
			MyAccountPage obj = new MyAccountPage(driver);
			boolean targetPage = obj.isMyAccountPageExists();
			Assert.assertTrue(targetPage);
		}
		catch(Exception e) {
			Assert.fail(e.toString());
		}
		
		logger.info("Finished TC002 Login Test");
	}
}
