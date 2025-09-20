package excel;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
	
	public static XSSFWorkbook wb;
	public static XSSFSheet sheet;
	public static XSSFRow row;
	public static XSSFCell cell;
	
	public ExcelReader()  {
		try {
			FileInputStream fis = new FileInputStream(new File("C:\\Users\\A1\\Desktop\\TestData.xlsx"));
			wb = new XSSFWorkbook(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public int rowsCount(String sheetName) {
		return wb.getSheet(sheetName).getPhysicalNumberOfRows();
		/*
		 sheet = wb.getSheet(sheetName);
		int noOfRows = sheet.getPhysicalNumberOfRows();
		return noOfRows;
		 */
	}
	public int cellsCount(String sheetName, int rowNo) {
		return wb.getSheet(sheetName).getRow(rowNo).getPhysicalNumberOfCells();
	}
	
	public String getStringData(String sheetName, int rowNo, int cellNo) {
		return wb.getSheet(sheetName).getRow(rowNo).getCell(cellNo).getStringCellValue();
	}
	public String getStringData(int sheetNo, int rowNo, int cellNo) {
		return wb.getSheetAt(sheetNo).getRow(rowNo).getCell(cellNo).getStringCellValue();
	}
	public double getDecimalData(String sheetName, int rowNo, int cellNo) {
		return wb.getSheet(sheetName).getRow(rowNo).getCell(cellNo).getNumericCellValue();
	}
	public int getNumberData(String sheetName, int rowNo, int cellNo) {
		return (int) wb.getSheet(sheetName).getRow(rowNo).getCell(cellNo).getNumericCellValue();
	}
	public boolean getBooleanData(String sheetName, int rowNo, int cellNo) {
		return wb.getSheet(sheetName).getRow(rowNo).getCell(cellNo).getBooleanCellValue();
	}
}
