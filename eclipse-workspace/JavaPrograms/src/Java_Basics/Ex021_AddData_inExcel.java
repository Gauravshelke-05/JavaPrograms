package s5_Data_Driven_Testing;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Ex021_AddData_inExcel {

	public static void main(String[] args) throws IOException 
	{
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\TestData\\AddData.xlsx");
		
		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet = wb.createSheet("Data");
		
		XSSFRow r1 = sheet.createRow(0);
		r1.createCell(0).setCellValue("abc");
		r1.createCell(1).setCellValue(10);
		
		XSSFRow r2 = sheet.createRow(1);
		r2.createCell(0).setCellValue("efg");
		r2.createCell(2).setCellValue(11);
		
		wb.write(file);
		wb.close();
		file.close();
		
	}

}
