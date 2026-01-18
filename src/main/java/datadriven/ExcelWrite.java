package datadriven;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWrite {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		 FileInputStream f=new FileInputStream(new File("C:\\Users\\91913\\Desktop\\data.xlsx"));
			
			XSSFWorkbook w=new XSSFWorkbook(f);
			
			XSSFSheet sh=w.getSheetAt(0);
			
			Cell c;
			
			for(int i=1; i<=sh.getLastRowNum();i++)
			{
				Row r=sh.getRow(0);
				
			if(r==null)
			{
				r=sh.createRow(0);
				//row 1
			}
			
			c=r.createCell(2); //column 2
			c.setCellValue("Test Status");
			
			FileOutputStream fo=new FileOutputStream("C:\\Users\\91913\\Desktop\\data.xlsx");
			
			w.write(fo);
			}
	}

}
