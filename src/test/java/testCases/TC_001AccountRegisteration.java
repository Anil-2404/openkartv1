package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.Homepage;
import pageObject.Registrationpage;
import testBase.Baseclass;

public class TC_001AccountRegisteration extends Baseclass {
	
	@Test
	public void verify_act_registration()
	
	{
		logger.info("-----Starting test case-----");
		try
		
		{
              Homepage hp=new Homepage(driver);
              
              hp.clickmyAccount();
              hp.clickmyRegister();
              logger.info("-----Clicked on Registration page-----");
              Registrationpage page=new Registrationpage(driver);
              logger.info("-----Entering customer details-----");
              page.setfirstname(randomString(5).toUpperCase());
              
              page.setlasttname(randomString(5).toUpperCase());
              
              page.setmail(randomString(5)+"@gmail.com");
              page.settelephone(randomNumber(10));
             
        String password =randomAlphaNumeric(8); //Object creation
            		 
              page.setpassword(password);
           page.setconfirmpassword(password);
              
              page.setPrivacypolicy();
       page.setclickcontinue();
             String confmsg= page.getConfirmationmsg();
             logger.info("-----validating expected message-----");
             
             if(confmsg.equals("Your Account Has Been Created!"))
             {
            	 Assert.assertTrue(true);
             }
             else 
             {
            	 logger.error("Test failed");
            	logger.debug("debugging");
            	 Assert.assertTrue(false);
             }
	}
         catch(Exception e)
         {
        	Assert.fail(); 
         }
          logger.info("finished test executing");
          
               }
    
}	
	
