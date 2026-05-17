package com.kodnest.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilityClass {
	
	FileInputStream fi;
	XSSFWorkbook workbook;
	XSSFSheet sheet;
	
	
	public ExcelUtilityClass(String path) throws IOException
	{
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheetAt(0);
	}
	
	public int getRowsCount()
	{
		return sheet.getLastRowNum();
	}
	
	public int getCellCount(int row)
	{
		return sheet.getRow(row).getLastCellNum();
	}
	
	public String getCellValue(int row, int col)
	{
		return sheet.getRow(row).getCell(col).toString();
	}
	

}
