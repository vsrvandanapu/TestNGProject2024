package excel;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class WriteExcelTest {
  @Test
  public void write() throws IOException {
	  FileOutputStream fos = new FileOutputStream(new File("C:\\Users\\A1\\Desktop\\Student.xlsx"));
	  XSSFWorkbook wb = new XSSFWorkbook();
	  XSSFSheet sheet = wb.createSheet("Selenium");
	  XSSFRow row = sheet.createRow(0);
	  XSSFCell cell = row.createCell(0);
	  cell.setCellValue("WebDriver");
	  cell = row.createCell(1);
	  cell.setCellValue("Yasaswini");
	  cell = row.createCell(2);
	  cell.setCellValue("Computech");
	  wb.write(fos);
	  wb.close();
	  
	  
	  
  }
}
