package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.Homepage;
import pageObject.Loginpage;
import pageObject.Myaccount;
import testBase.Baseclass;

public class TC_002LoginTest extends Baseclass{
	@Test
	public void verifyLogin()
	{
		logger.info("***test case started****");
		try {
		Homepage hp=new Homepage(driver);
		hp.clickmyAccount();
		hp.clickLogin();
		
		Loginpage lp=new Loginpage(driver);
		Thread.sleep(3000);
		lp.setemail("aggeanil@gmail.com");
		Thread.sleep(3000);
		lp.setpassword("test@1234");
		lp.login();
		
		Myaccount macc=new Myaccount(driver);
		boolean targetpage=macc.accountDiplay();
		
		Assert.assertTrue(targetpage);
	}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("*** test case finished***");
	}
	
	

}
