package excel;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ReadExcelFileTest {
  @Test
  public void readData() throws IOException {
	  FileInputStream fis = new FileInputStream(new File("C:\\Users\\A1\\Desktop\\Data.xlsx"));
	  XSSFWorkbook wb = new XSSFWorkbook(fis);
	  XSSFSheet sheet = wb.getSheet("CIS");
	  XSSFRow row = sheet.getRow(0);
	  XSSFCell cell = row.getCell(0);
	  boolean booleanValue = cell.getBooleanCellValue();
	  System.out.println(booleanValue);
	  cell = row.getCell(1);
	  String stringValue = cell.getStringCellValue();
	  System.out.println(stringValue);
	  cell = row.getCell(2);
	  int numberValue = (int) cell.getNumericCellValue();
	  System.out.println(numberValue);
	  cell = row.getCell(3);
	  double decimalValue =  cell.getNumericCellValue();
	  System.out.println(decimalValue);
	  wb.close();
	  
  }
}
