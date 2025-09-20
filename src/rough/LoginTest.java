package rough;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTest {
	@BeforeTest
	public void connectDB(){
		System.out.println("*******Connecting to DB*******");
	}
	@BeforeClass // Pre Codndition
	public void openBrowser() {
		System.out.println("~~~~~~Opening the browser~~~~~~");
	}
	@BeforeMethod  // Pre Codndition
	public void openApp() {
		System.out.println("------Opening the application------");
	}
	@Test
	public void doLogin() {
		System.out.println("Executing the do Login test");
	}
	
	@Test
	public void userReg() {
		System.out.println("Executing the user registration test");
	}
	@AfterMethod // Post Codndition
	public void closeApp() {
		System.out.println("------Closing the applciation------");
	}
	
	@AfterClass // Post Codndition
	public void closeBrowser() {
		System.out.println("~~~~~~Closing the browser~~~~~~");
	}

	@AfterTest
	public void disconnectDB(){
		System.out.println("*******DisConnecting from DB*******");
	}
}
