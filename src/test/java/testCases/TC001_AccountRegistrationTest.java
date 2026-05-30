package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	

	@Test(groups={"Regression","Master"})
	public void verify_account_registration() throws InterruptedException {
		
		try {
			
		
		logger.info("**** Starting TC001_AccountRegistrationTest");
		HomePage hp = new HomePage(driver);
		
		hp.clickMyAccount();
		logger.info("**** Click on My Account ******");
		hp.clickRegister();
		logger.info("**** Click on Register Link ******");
		
		 AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		 
		 logger.info("**** Providing Customer Details ******");
		 regpage.setFirstName(randomString().toUpperCase());
		 regpage.setLastName(randomString().toUpperCase());
		 regpage.setEmail(randomString() + "@gmail.com");
		 regpage.setTelephone(randomNumber());
		 
		 String password = randomPassword();
		 
		 regpage.setPassword(password);
		 regpage.setConfirmPassword(password);
		 regpage.setPrivacyPolicy();
		 Thread.sleep(2000);
		 regpage.clickContinue();
		 
		 logger.info("***** Validating Expected Message");
		 String confmsg = regpage.getConfirmationMsg();
		 if(confmsg.equals("Your Account Has Been Created!")) {
			 Assert.assertTrue(true);
		 }else {
			 logger.error("Test Faild...");
				logger.debug("Debug logs..");
				Assert.assertTrue(false);
		 }
//		 Assert.assertEquals(confmsg, "Your Account Has Been Created!!!");
		} catch(Exception e){
			
			
			Assert.fail();
			
		}
		
		 logger.info("***** Finish Test Case");


	}
	


}
