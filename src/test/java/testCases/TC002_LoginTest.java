package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	
	@Test(groups={"Sanity", "Master"})
	public void verify_Login() {
		logger.info("**** Staring TC_002_loginTest");
		try {
			
		
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.ClickLogin();
		
		Thread.sleep(2000);
		
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetPage = macc.isMyAccountPageExist();
		
		//Assert.assertEquals(targetPage, true, "Login Faild");
		Assert.assertTrue(targetPage);
		}catch (Exception e) {
			Assert.fail();
		}
		logger.info("**** Finish  TC_002_loginTest");

	}
}
