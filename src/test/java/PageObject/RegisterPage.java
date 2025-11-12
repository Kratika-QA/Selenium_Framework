package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage 
{
	public RegisterPage(WebDriver d)
	{
		super(d);
	}
	
	//WebElements
    @FindBy(xpath="//input[@id='input-firstname']") WebElement FName;
    @FindBy(xpath="//input[@id='input-lastname']") WebElement LName;
    @FindBy(xpath="//input[@id='input-email']") WebElement Email;
    @FindBy(xpath="//input[@id='input-telephone']") WebElement PhNo;
    @FindBy(xpath="//input[@id='input-password']") WebElement psw;
    @FindBy(xpath="//input[@id='input-confirm']") WebElement CPsw;
    @FindBy(xpath="//input[@name='agree']") WebElement PolicyCheckboc;
    @FindBy(xpath="//input[@value='Continue']") WebElement Continue;
    @FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement CofirmMessage;
    
    //Action Methods
    
    public void EnterFname(String fname)
    {
    	FName.sendKeys(fname);
    }
    
    public void EnterLname(String lname)
    {
    	LName.sendKeys(lname);
    }
    
    public void EnterEmail(String email)
    {
    	Email.sendKeys(email);
    }
    
    public void EnterPhNo(String pno)
    {
    	PhNo.sendKeys(pno);
    }
    
    public void EnterPassword(String pwd)
    {
    	psw.sendKeys(pwd);
    }
    
    public void EnterCnPassword(String pwd)
    {
    	CPsw.sendKeys(pwd);
    }
    
    public void ClickPolicyCheckBox()
    {
    	PolicyCheckboc.click();
    }
    
    public void ClickContinue()
    {
    	Continue.click();
    }
    
    
    public String getMessaage()
    {
    	try
    	{
    		return (CofirmMessage.getText());
    	}
    	catch(Exception e)
    	{
    		return(e.getMessage());
    	}
    }
    
}
