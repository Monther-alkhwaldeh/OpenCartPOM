package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
	public LoginPage(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement emailTxt;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement passTxt;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement loginBtn;
	
	public void setEmail(String email) {
		
		emailTxt.sendKeys(email);
	}
	
public void setPassword(String pwd) {
		
	passTxt.sendKeys(pwd);
	}

public void ClickLogin() {
	
	loginBtn.click();
	}

	
	
	

}
