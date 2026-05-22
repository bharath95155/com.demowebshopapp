package genericUtilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtile {
 protected	FileInputStream fis;
 protected Workbook book;
	public String readData(String sheetName, int row, int column)  {
		//Step 1: Convert Excel File Into Java Readable File
		 try {
			fis=new FileInputStream("./src/test/resources/Testspecificdata.xlsx");
		 } catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		 }
		
		//Step 2:Create Workbook Using WorkbookFactory
	     try {
			book = WorkbookFactory.create(fis);
		} catch (EncryptedDocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//Step 3:Read the String Data
		String data = book.getSheet(sheetName).getRow(row).getCell(column).getStringCellValue();
		
		return data;
		
	}
	
	
	
	
}
