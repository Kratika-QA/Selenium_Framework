package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage
{
	public LoginPage(WebDriver d)
	{
		super(d);
	}
	
	//Web Element
	public String title="My Account";
	@FindBy(xpath="//input[@id='input-email']") WebElement uname;
	@FindBy(xpath="//input[@id='input-password']") WebElement psw;
	@FindBy(xpath="//input[@value='Login']") WebElement loginButton;
	
	//action Methods
	public void enterUsername(String usname)
	{
		uname.sendKeys(usname);
	}
	
	public void enterPassword(String pwd)
	{
		psw.sendKeys(pwd);
	}
	
	public void clickLoging()
	{
		loginButton.click();
	}

}
