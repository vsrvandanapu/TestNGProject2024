package rough2;

import org.testng.annotations.Test;

public class LoginTest {
	@Test(groups="BVT")
	public void doLogin() {
		System.out.println("Executing the do Login test");
	}
	
	@Test(groups="BVT")
	public void userReg() {
		System.out.println("Executing the user registration test");
	}
}