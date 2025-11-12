package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage
{
	public HomePage(WebDriver d)
	{
		super(d);
	}
	
	@FindBy(xpath="//span[normalize-space()='My Account']") WebElement MyAccountLink;
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Register']") WebElement RegLink;
	@FindBy(xpath="//a[normalize-space()='Login']") WebElement LoginLink;
	
	public void clickMyAccount()
	{
		MyAccountLink.click();
	}
	
	public void clickReg()
	{
		RegLink.click();
	}
	
	public void clickLogin()
	{
		LoginLink.click();
	}
}
