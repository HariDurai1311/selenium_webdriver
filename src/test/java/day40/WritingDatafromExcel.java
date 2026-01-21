package day40;

import java.io.FileOutputStream;
import java.io.IOException;
//import java.util.Scanner;

//import org.apache.poi.xssf.usermodel.XSSFCell;
//import org.apache.poi.xssf.usermodel.XSSFRow;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//Excel File--->Workbook --->Sheets--->Rows--->Cells
public class WritingDatafromExcel {

	public static void main(String[] args) throws IOException {
		
		FileOutputStream file=new FileOutputStream(System.getProperty("user.dir") +"\\testdata\\myfile_Dynamic.xlsx");
		
		XSSFWorkbook workbook=new XSSFWorkbook();
		
		//XSSFSheet sheet=workbook.createSheet("Data");
		
		/*Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter required no of rows");
		int Noofrows=sc.nextInt();
		
		System.out.println("Enter required no of cells");
		int Noofcells=sc.nextInt();
		
		for (int r=0; r<=Noofrows;r++) {
			XSSFRow currentrow=sheet.createRow(r);
			
			for(int c=0;c<Noofcells;r++)
			{
				XSSFCell cell=currentrow.createCell(c);
				cell.setCellValue(sc.next());
		}
		}*/
		
				workbook.write(file);//Attach workbook to file
				workbook.close();
				file.close();
				
				System.out.println("File is created");
		

	}

}
