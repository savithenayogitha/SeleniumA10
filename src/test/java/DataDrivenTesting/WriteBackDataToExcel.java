package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteBackDataToExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		//convert physical file to java obj
		FileInputStream fis = new FileInputStream("./src/test/resources/Test Data.xlsx");
		
		//fetch the workbook
		Workbook wb = WorkbookFactory.create(fis);
		
		//fetch the sheet
		Sheet sh = wb.getSheet("data");
		
		//fetch the row
		//Row r = sh.getRow(1);
		Row r = sh.createRow(7);
		
		//create cell
		Cell c = r.createCell(2);
		
		
		//passing the data
		c.setCellValue("selenium");
		
		//convert property obj to physical file
		FileOutputStream fos=new FileOutputStream("C:\\Users\\Savit\\OneDrive\\Desktop\\Test Data.xlsx");
		
		//save the data
		wb.write(fos);
		
		wb.close();

	}

}
