package advanceselenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataInExcelFile {

	public static void main(String[] args) throws Throwable {
		FileInputStream fis = new FileInputStream("C:\\Users\\Shivani\\Desktop\\data\\testScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("product");
		Row row = sh.getRow(2);
		Cell cel = row.getCell(3);
		String data = cel.getStringCellValue();
		System.out.println(data);
//		Cell cel1 = row.createCell(3);
		cel.setCellValue("Green");
		FileOutputStream fos = new FileOutputStream("C:\\Users\\Shivani\\Desktop\\data\\testScriptData.xlsx");
		wb.write(fos);
		wb.close();
		System.out.println("=====executed====");
	}
	

}
