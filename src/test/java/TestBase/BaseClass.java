package TestBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass 
{
public WebDriver d;
public  Logger logger;// logger
public Properties p;// properties file
	
	@BeforeClass
	@Parameters({"os", "browser"})
	public void setUp(String os, String br) throws 
IOException
	{
		//loading config.properties file
		FileReader file=new FileReader("./src/test/resources/resource.properties");
		p=new Properties();
		p.load(file);
		
		logger=LogManager.getLogger(this.getClass());
		//d=new ChromeDriver();
		switch(br)
		{
		case "chrome" : d=new ChromeDriver(); 
		break;
		case "edge" : d=new EdgeDriver(); 
		break;
		case "firefox" : d=new FirefoxDriver(); 
		break;
		default : System.out.println("Invalid browser name"); 
		return;
		}
		
		d.manage().deleteAllCookies(); // delete all the cookies from chrome
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		d.get(p.getProperty("appUrl")); // reading url
		d.manage().window().maximize();
	}
	
	@AfterClass
	public void tearDown()
	{
		d.quit();
	}
	
	public String randomString()
	{
		String generatedStr=RandomStringUtils.randomAlphabetic(5);
		return generatedStr;
	}
	
	public String randomNumber()
	{
		String randomNum=RandomStringUtils.randomNumeric(10);
		return randomNum;
	}
	
	public String randomPwd()
	{
		String Str=RandomStringUtils.randomAlphabetic(3);
		String Num=RandomStringUtils.randomNumeric(3);
		
		return (Str+"@"+Num);
	}

}
