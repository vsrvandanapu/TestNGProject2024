package excel;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class CreateExcelFileTest {
  @Test
  public void create() throws IOException {
	  
	  File filePath = new File("C:\\Users\\A1\\Desktop\\Yasaswini.xlsx");
	  FileOutputStream fos = new FileOutputStream(filePath);
	  XSSFWorkbook wb = new XSSFWorkbook();
	  wb.write(fos);
	  wb.close();
	  System.out.println("Excle file is created..");
	  
  }
}
