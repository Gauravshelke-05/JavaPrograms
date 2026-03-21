package s5_Data_Driven_Testing;

import java.io.FileInputStream; 
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//Excel file > workbook > Sheet > Row > cell


public class EX019_Extract_data_from_excel 
{
	public static void main(String[] args) throws IOException 
	{
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\testdata.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		//workbook.getSheetAt(0);
				
		int totalrows = sheet.getLastRowNum();	
		int totalcells=sheet.getRow(1).getLastCellNum();
				
		
		System.out.println("Total rows :" + totalrows);
		System.out.println("Total cell :" + totalcells);
		
		for (int r = 0; r <= totalrows; r++) 
		{
			XSSFRow currentrow = sheet.getRow(r);
			
			for (int c = 0;c<totalcells; c++)
			{
				XSSFCell cell = currentrow.getCell(c);
				System.out.print(cell.toString() + "\t");
			}
			System.out.println("");
		}
				
		
		
		
	}
}
