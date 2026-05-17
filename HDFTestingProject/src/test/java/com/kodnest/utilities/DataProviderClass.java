package com.kodnest.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviderClass {
	
	@DataProvider(name="LoginData")
	public String[][] getData() throws IOException
	{
		String path = "./testData/LoginData.xlsx";
		
		ExcelUtilityClass eu = new ExcelUtilityClass(path);
		
		int totalRows = eu.getRowsCount();
		
		int totalCols = eu.getCellCount(1);
		
		String loginData[][] = new String[totalRows][totalCols];
		
		for(int i=1; i<=totalRows; i++)
		{
			for(int j=0; j<totalCols; j++)
			{
				loginData[i-1][j] = eu.getCellValue(i, j);
			}
		}
		
		return loginData;
	}

}
