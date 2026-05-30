package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {

		super(driver);

	}

	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement txtFirstname;

	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement txtLastname;

	@FindBy(xpath = "//input[@id='input-email']")
	WebElement txtEmail;

	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement txtTelephone;

	@FindBy(xpath = "//input[@id='input-password']")
	WebElement txtPassword;
	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement txtConfirmPassword;

	@FindBy(xpath = "//input[@name='agree']")
	WebElement chkdPolicy;

	@FindBy(xpath = "//input[@value='Continue']")
	WebElement BtnContinue;
	
	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement ConfirmationMsg;
	

	public void setFirstName(String fname) {
		txtFirstname.sendKeys(fname);
		}
	
	public void setLastName(String lname) {
		txtLastname.sendKeys(lname);
		}
	
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
		}
	
	public void setTelephone(String telephone) {
		txtTelephone.sendKeys(telephone);
		}
	
	public void setPassword(String password) {
		txtPassword.sendKeys(password);
		}
	
	public void setConfirmPassword(String confirmPassword) {
		txtConfirmPassword.sendKeys(confirmPassword);
		}
	
	public void setPrivacyPolicy() {
		chkdPolicy.click();
		}
	
	public void clickContinue() {
		BtnContinue.click();
		}
	
	public String getConfirmationMsg() {
		try {
			
			
			return (ConfirmationMsg.getText());
		}catch (Exception e) {
			return(e.getMessage());
		}
	}

}

//By.xpath("//input[@id='input-firstname']")
//By.xpath("//input[@id='input-lastname']")
//By.xpath("//input[@id='input-email']")
//By.xpath("//input[@id='input-telephone']")
//By.xpath("//input[@id='input-password']")
//By.xpath("//input[@id='input-confirm']")
//By.xpath("//label[normalize-space()='Yes']")
//By.xpath("//input[@value='0']")
//By.xpath("//input[@name='agree']")
//By.xpath("//input[@value='Continue']")