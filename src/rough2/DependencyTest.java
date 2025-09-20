package rough2;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyTest {
  @Test(groups="Reg")
  public void custReg() {
	  System.out.println("Executing the custReg testcase");
	  Assert.fail("Cust reg was not successfull");
  }
  
  @Test(dependsOnMethods = "custReg", groups="Reg")
  public void login() {
	  System.out.println("Executing the login testcase");
  }
}
