package excel;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Parameterization2 {
	
	@Test(dataProvider = "test1")
	public void login(String uName, String pwd) {
		System.out.println("User Name : " + uName+ "  " + "Password : " + pwd);
	}
	

	@DataProvider(name="test1")
	public static Object[][] getData(){
		Object[][] data = new Object[4][2];
		data[0][0] = "Yasaswini";
		data[0][1] = "Password";
		
		data[1][0] = "Vasu";
		data[1][1] = "Password1";
		
		data[2][0] = "Neelima";
		data[2][1] = "Password@";
		
		data[3][0] = "Anusha";
		data[3][1] = "Password123";
		
		return data;
	}
}
