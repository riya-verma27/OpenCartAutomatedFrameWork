package testCases;
import org.testng.annotations.Test;
import org.testng.Assert;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{

	@Test(groups={"Regression","Master"})
	public void verify_account_registration() {
		logger.info("******  Starting TC001_AccountRegistrationTest  ******");
		
		try {
		HomePage obj = new HomePage(driver);
		
		obj.linkMyAccount();
		logger.info("Clicked My Account Link");
		
		obj.registerAccount();
		logger.info("Clicked on Register Link");
		
		AccountRegistrationPage acp = new AccountRegistrationPage(driver);
		logger.info("Providing customer details");
		acp.setFirstName(randomString().toUpperCase());
		acp.setLastName(randomString().toUpperCase());
		acp.setEmail(randomString()+"@yopmail.com");
		
		String password = randomPassword();
		acp.setTelephone(randomNumber());
		acp.setPassword(password);
		acp.setConfirmPassword(password);
		acp.setPrivacyPolicy();
		acp.clickContinue();
		String regMsg = acp.getConfirmationMsg();
		if(regMsg.equals("Your Account Has Been Created!"))
		{
		    Assert.assertTrue(true);
		}
		else {
		    logger.error("Test Failed");
		    Assert.fail();
		}
		}
		catch(Exception e) {
		    logger.error("Test Failed", e);
		    Assert.fail();
		}
	}
	
}
