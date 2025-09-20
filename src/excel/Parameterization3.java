package excel;

import java.io.FileNotFoundException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Parameterization3 {
	
	public static ExcelReader excel;
	@Test(dataProvider = "test1")
	public void login(String uName, String pwd) {
		System.out.println("User Name : " + uName+ "  " + "Password : " + pwd);
	}
	

	@DataProvider(name="test1")
	public static Object[][] getData() throws FileNotFoundException{
		if(excel == null) {
			excel = new ExcelReader();
		}
		String sheetName = "Test";
		
		int rows = excel.rowsCount(sheetName);
		System.out.println("Total rows : " + rows);
		System.out.println("Total cols : " + excel.cellsCount(sheetName, 0));
		Object[][] data = new Object[rows][2];
		
		for(int rowNo = 0; rowNo<rows; rowNo++)
		{
			data[rowNo][0] = excel.getStringData(sheetName, rowNo, 0);
			data[rowNo][1] = excel.getStringData(sheetName, rowNo, 1);
		}
		return data;
		/*
		data[0][0] = "Yasaswini";
		data[0][1] = "Password";
		
		data[1][0] = "Vasu";
		data[1][1] = "Password1";
		
		data[2][0] = "Neelima";
		data[2][1] = "Password@";
		
		data[3][0] = "Anusha";
		data[3][1] = "Password123";*/
		
		
	}
}
