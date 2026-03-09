package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement email;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement password;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement loginBtn;
	
	public void setEmail(String emailVal) {
		email.sendKeys(emailVal);
	}
	
	public void setPassword(String passwordVal) {
		password.sendKeys(passwordVal);
	}
	
	public void clickLogin() {
		loginBtn.click();
	}
}
