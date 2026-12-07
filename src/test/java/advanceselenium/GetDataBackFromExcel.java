package advanceselenium;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class GetDataBackFromExcel {

	public String getDataFromExcel(String sheet, int row, int cell) throws Throwable {

		FileInputStream fis = new FileInputStream("C:\\Users\\Shivani\\Desktop\\data\\testScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		wb.close();
		return data;

	}

	public void setDataIntoExcel(String sheetName, int rowNum, int cellNum, String data, CellType type)throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Shivani\\Desktop\\data\\testScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		
		if(wb.getSheet(sheetName).getRow(rowNum)==null) {
			wb.getSheet(sheetName).createRow(rowNum);
			wb.getSheet(sheetName).getRow(rowNum).createCell(cellNum);
		}else {
			wb.getSheet(sheetName).getRow(rowNum).createCell(cellNum);
		}
		wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).setCellValue(data);

		FileOutputStream fos = new FileOutputStream("C:\\Users\\Shivani\\Desktop\\data\\testScriptData.xlsx");
		wb.write(fos);
		wb.close();
	}

	public static void main(String[] args) throws Throwable {
		GetDataBackFromExcel xutil = new GetDataBackFromExcel();
		xutil.setDataIntoExcel("org", 12, 0, "TC_ID", CellType.STRING);
		System.out.println(xutil.getDataFromExcel("org", 3, 2));
		
	}

}
