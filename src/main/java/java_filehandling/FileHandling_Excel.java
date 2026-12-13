package java_filehandling;

import java.io.FileInputStream;
import java.text.SimpleDateFormat;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class FileHandling_Excel 
{
	public static void main(String[] args) throws Exception 
	{
		/*
		for(int i=1; i <=10; i++) 
		{
			System.out.println(i);
			
		}
		
		for(int j=10; j>=1; j--) 
		{
			System.out.println(j);
			
		}
		*/
		
		/*
		FileInputStream fis = new FileInputStream("./testdata/login_data.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet1 = wb.getSheet("login");
		
		int nr = sheet1.getPhysicalNumberOfRows(); //nr = 4
		
		for(int i =0; i<nr; i++) 
		{
			XSSFRow row = sheet1.getRow(i); // i = 0, 1, 2, 3
			int nc = row.getPhysicalNumberOfCells();
			
			for(int j=0; j<nc; j++) 
			{
				XSSFCell col = row.getCell(j); // i=0; nc=3, j = 0, 1, 2
				System.out.print(col.getStringCellValue() + " ");
				
			}
			System.out.println();
			
			
		}
		*/
		
		FileInputStream fis = new FileInputStream("./testdata/login_data.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet1 = wb.getSheet("register");
		
		int nr = sheet1.getPhysicalNumberOfRows(); //nr = 4
		
		for(int i =0; i<nr; i++) 
		{
			XSSFRow row = sheet1.getRow(i); // i = 0, 1, 2, 3
			int nc = row.getPhysicalNumberOfCells();
			
			for(int j=0; j<nc; j++) 
			{
				XSSFCell col = row.getCell(j); // i=0; nc=3, j = 0, 1, 2
				
				if(col.getCellType() == CellType.STRING)
				{
					System.out.print(col.getStringCellValue() + " ");
					
				}
				
				else if(col.getCellType() == CellType.BOOLEAN)
				{
					System.out.print(col.getBooleanCellValue() + " ");
					
				}
				else if(col.getCellType() == CellType.NUMERIC)
				{
					if(DateUtil.isCellDateFormatted(col))
					{	
						SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
						System.out.print(sdf.format(col.getDateCellValue()) + " ");
						
					}
					else
					{
						System.out.print(col.getNumericCellValue() + " ");
					}
					
					
					
				}
				
				
			}
			System.out.println();
			
			
		}
		/*
		//first row
		XSSFRow row1 = sheet1.getRow(0);
		
		XSSFCell col1 = row1.getCell(0); //column1
		
		System.out.print(col1.getStringCellValue() + " ");
		
		
		XSSFCell col2 = row1.getCell(1); //column2
		
		System.out.print(col2.getStringCellValue() + " ");
		
		System.out.println(); //next line
		
		//second row
				XSSFRow row2 = sheet1.getRow(1);
				
				XSSFCell col21 = row2.getCell(0); //column1
				
				System.out.print(col21.getStringCellValue() + " ");
				
				
				XSSFCell col22 = row2.getCell(1); //column2
				
				System.out.print(col22.getStringCellValue() + " ");
		*/		
	}

}
