package TestCases;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.*;
import PageObject.HomePage;
import PageObject.RegisterPage;
import TestBase.BaseClass;

public class TC_Registration_001 extends BaseClass
{	
	@Test
	public void Register()
	{
		logger.info("*** Started*****");
		
		try {
		HomePage hp=new HomePage(d);
		hp.clickMyAccount();
		logger.info("*** Account clicked*****");
		hp.clickReg();
		logger.info("*** Reg clicked *****");
		
		RegisterPage rp=new RegisterPage(d);
		rp.EnterFname(randomString().toUpperCase());
		rp.EnterLname(randomString().toUpperCase());
		//rp.EnterEmail("kratika@gmail.com");// Static data
		rp.EnterEmail(randomString()+"@gmail.com"); // Dynamic data
		rp.EnterPhNo(randomNumber());
		
		String pwd=randomPwd();
		rp.EnterPassword(pwd);
		rp.EnterCnPassword(pwd);
		logger.info("*** Provided all data*****");
		
		rp.ClickPolicyCheckBox();
		rp.ClickContinue();
		
		String CnfMessage=rp.getMessaage();
		
		/*if(CnfMessage.equals("Your Account Has Been Created!***"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.debug("Debug");
			logger.error("error");
			Assert.assertTrue(false);
		}*/
		
		Assert.assertEquals(CnfMessage, "Your Account Has Been Created!");
		}
		
		catch(Exception e)
		{
			Assert.fail();
		}
	}
}
