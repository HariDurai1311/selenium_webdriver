package day40;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//Excel File--->Workbook --->Sheets--->Rows--->Cells
public class ReadingDatafromExcel {

	public static void main(String[] args) throws IOException {
		
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+ "\\testdata\\testdata.xlsx");
		
		XSSFWorkbook workbook=new XSSFWorkbook(file); 
		
		XSSFSheet sheet =workbook.getSheet("Sheet1");
		
		int totalrows = sheet.getLastRowNum();
		int totalcells =sheet.getRow(1).getLastCellNum();
		System.out.println("Total number of rows: " +totalrows);//Rows will starts from 0
		System.out.println("Total number of cells: " +totalcells);//Cells will starts from 1
		
		for (int r=0; r<=totalrows; r++)
		{
			XSSFRow currentrows=sheet.getRow(r);
			for (int c=0; c<totalcells; c++)
			{
				XSSFCell currentcell= currentrows.getCell(c);
						System.out.print(currentcell.toString()+"\t");
			}
			System.out.println();
		}
		
		workbook.close();
		file.close();
		
		
		
		

	}

}
