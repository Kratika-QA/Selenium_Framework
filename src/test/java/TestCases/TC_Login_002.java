package TestCases;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.HomePage;
import PageObject.LoginPage;
import PageObject.MyAccountPage;
import TestBase.BaseClass;

public class TC_Login_002 extends BaseClass
{
	public Properties p;

	@Test
	public void Login() throws IOException
	{
		FileReader file=new FileReader("./src/test/resources/resource.properties");
		p=new Properties();
		p.load(file);
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		HomePage hp=new HomePage(d);
		hp.clickMyAccount();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(d);
		lp.enterUsername(p.getProperty("uname"));
		lp.enterPassword(p.getProperty("pwd"));
		lp.clickLoging();
		
		MyAccountPage map=new MyAccountPage(d);
		boolean title=map.isMyAccountPage();
		Assert.assertTrue(title);
		
	}

}
