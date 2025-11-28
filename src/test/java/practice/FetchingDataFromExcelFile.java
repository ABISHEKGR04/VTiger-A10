package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.*;

import genericUtility.ExcelUtility;

public class FetchingDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream fis=new FileInputStream("D:\\Excel\\TestData.xlsx");
//		Workbook wb=WorkbookFactory.create(fis);
//		Sheet sh=wb.getSheet("Cars");
//		Row r=sh.getRow(3);
//		Cell c=r.getCell(1);
//		String value=c.getStringCellValue();
//		int lastRowNum=sh.getLastRowNum();
//		DataFormatter df=new DataFormatter();
//		for(int i=0;i<=lastRowNum;i++) {
//			Row r=sh.getRow(i);
//			int lastCellNum=r.getLastCellNum();
//			for(int j=0;j<lastCellNum;j++) {
//				Cell c=r.getCell(j);
//				String value=df.formatCellValue(c);
//				System.out.print(value+" ");
//			}
//			System.out.println();
//		}
//		String value1=d.formatCellValue(c);
//		System.out.println(value1);
		ExcelUtility eu=new ExcelUtility();
		ArrayList<String> value=eu.getMultipleDataFromExcel("Cars",0,3);
		System.out.println(value);
		
	}

}
