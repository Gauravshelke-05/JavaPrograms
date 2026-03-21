package s5_Data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Ex020_Get_specificData 
{
	public static void main(String[] args) throws IOException 
	{
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\testdata.xlsx");
		
		XSSFWorkbook wb=new XSSFWorkbook(file);
		XSSFSheet sheet = wb.getSheetAt(1);
		XSSFCell text = sheet.getRow(1).getCell(1);
		
		System.out.println(text);
		
	}
}
