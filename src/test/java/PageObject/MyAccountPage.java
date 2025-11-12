package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage
{
	public MyAccountPage(WebDriver d)
	{
		super(d);
	}
	
	@FindBy(xpath="//h2[text()='My Account']") WebElement pageTitle;

	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']") WebElement logoutButton;
	
	public boolean isMyAccountPage()
	{
		try {
			return(pageTitle.isDisplayed());
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
	public void clickLogout()
	{
		logoutButton.click();
	}
}
