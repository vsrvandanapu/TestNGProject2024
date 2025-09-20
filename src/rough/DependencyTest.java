package rough;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyTest {
  @Test
  public void custReg() {
	  System.out.println("Executing the custReg testcase");
	  Assert.fail("Cust reg was not successfull");
  }
  
  @Test(dependsOnMethods = "custReg")
  public void login() {
	  System.out.println("Executing the login testcase");
  }
}
