package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.*;

/**
 * This is utility class which works with excel file
 * @author Abi
 * @version 29-10.2025
 */
public class ExcelUtility {
	public String getSingleDataFromExcel(String sheetName,int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException{
		FileInputStream fis=new FileInputStream(IPathUtility.excelPath);
		Workbook wb=WorkbookFactory.create(fis);
		Cell c=wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
		DataFormatter df=new DataFormatter();
		String value=df.formatCellValue(c);
		return value;
	}
	/**
	 * This is generic method to fetch multiple data from the excel file
	 * @param sheetName
	 * @param startrowIndex
	 * @param startcellIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public ArrayList<String> getMultipleDataFromExcel(String sheetName,int startrowIndex,int startcellIndex) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("D:\\Excel\\TestData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheetName);
		int lastRowNum=sh.getLastRowNum();
		DataFormatter df=new DataFormatter();
		ArrayList<String> a1=new ArrayList<String>(); 
		for(int i=startrowIndex;i<=lastRowNum;i++) {
			Row r=sh.getRow(i);
			int lastCellNum=r.getLastCellNum();
			for(int j=startcellIndex;j<lastCellNum;j++) {
				Cell c=r.getCell(j);
				String value=df.formatCellValue(c);
				a1.add(value);
			}
		}
		return a1;
	}
	/**
	 * This is generic method to write the data in excel file
	 * @param sheetName
	 * @param rowIndex
	 * @param cellIndex
	 * @param cellValue
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public void writeDataToExcel(String sheetName
			,int rowIndex,int cellIndex,String cellValue) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream(IPathUtility.excelPath);
		Workbook wb=WorkbookFactory.create(fis);
		Cell c=wb.getSheet(sheetName).createRow(rowIndex).createCell(cellIndex);
		c.setCellValue(cellValue);
		FileOutputStream fos=new FileOutputStream(IPathUtility.excelPath);
		wb.write(fos);
	}
}
