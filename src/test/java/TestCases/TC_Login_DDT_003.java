package TestCases;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.HomePage;
import PageObject.LoginPage;
import PageObject.MyAccountPage;
import TestBase.BaseClass;
import Utilities.DataProviderClass;

public class TC_Login_DDT_003 extends BaseClass
{
	@Test(dataProvider="LoginData", dataProviderClass=DataProviderClass.class)
	public void Login(String email, String pwd, String exp) throws IOException
	{
		try {
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		HomePage hp=new HomePage(d);
		hp.clickMyAccount();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(d);
		lp.enterUsername(email);
		lp.enterPassword(pwd);
		lp.clickLoging();
		
		MyAccountPage map=new MyAccountPage(d);
		boolean title=map.isMyAccountPage();
		
		if(exp.equalsIgnoreCase("valid"))
		{
			if(title==true)
			{
				Assert.assertTrue(true);
				map.clickLogout();
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
	
		}catch(Exception e)
		{
			Assert.fail();
		}
	}
}
