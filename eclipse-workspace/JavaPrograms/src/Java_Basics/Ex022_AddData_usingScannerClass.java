package s5_Data_Driven_Testing;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Ex022_AddData_usingScannerClass {

	public static void main(String[] args) throws IOException 
	{
		FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\TestData\\DynamicData.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("DynamicData");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("How many no of rows u want to create?");
		int noofrows = sc.nextInt();
		
		System.out.println("How many cells u want to create?");
		int noofcells = sc.nextInt();
		
		System.out.println("Enter data");
		for(int r=0;r<noofrows;r++)
		{
			XSSFRow currentrow = sheet.createRow(r);
			
			for(int c=0;c<noofcells;c++)
			{
				XSSFCell cell = currentrow.createCell(c);
				cell.setCellValue(sc.next());
			}
		}
		
		workbook.write(file);
		workbook.close();
		file.close();
		
		System.out.println("Table got created.....");
		
	}

}
