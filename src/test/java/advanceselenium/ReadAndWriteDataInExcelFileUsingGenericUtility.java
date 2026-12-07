package advanceselenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadAndWriteDataInExcelFileUsingGenericUtility {
	
	public String getDataFromExcel(String sheet, int row, int cel) throws Exception{
		FileInputStream fis = new FileInputStream("C:\\Users\\Shivani\\Desktop\\data\\testScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheet);
		String data = sh.getRow(row).getCell(cel).getStringCellValue();
		return data;
		
	}
	
	public static void main(String[] args) throws Throwable {
		ReadAndWriteDataInExcelFileUsingGenericUtility rExcel = new ReadAndWriteDataInExcelFileUsingGenericUtility();
		
		System.out.println(rExcel.getDataFromExcel("product", 2, 1));
	}

}
