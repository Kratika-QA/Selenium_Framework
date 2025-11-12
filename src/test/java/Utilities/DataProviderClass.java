package Utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviderClass 
{
	@DataProvider(name="LoginData")
	public String[][] getData() throws IOException
	{
		String path=".\\TestData\\loginData.xlsx";
		ExcelUtility xlutil=new ExcelUtility(path);
		
		int totalrows=xlutil.getRowCount("data");
		int totalcols=xlutil.getCellCount("data", 1);
		
		String logindata[][]=new String[totalrows][totalcols];
		
		for(int i=1;i<=totalrows;i++)
		{
			for(int j=0;j<totalcols;j++)
			{
				logindata[i-1][j]=xlutil.getCellData("data", i, j);
			}
		}
		return logindata;
		
	}
}
