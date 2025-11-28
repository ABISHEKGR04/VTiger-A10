package practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class WritingDataToExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

//		FileInputStream fis=new FileInputStream("D:\\Excel\\TestData.xlsx");
//		Workbook wb=WorkbookFactory.create(fis);
//		Cell c=wb.getSheet("Trees").createRow(1).createCell(2);
//		c.setCellValue("Mango Tree");
//		FileOutputStream fos=new FileOutputStream("D:\\Excel\\TestData.xlsx");
//		wb.write(fos);
		ExcelUtility eu=new ExcelUtility();
		eu.writeDataToExcel("Trees", 0, 0, "Banana Tree");
	}

}
