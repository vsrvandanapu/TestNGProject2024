package rough2;

import org.testng.annotations.Test;

public class PriorityTest {
  @Test(priority=1, groups="func")
  public void one() {
	  System.out.println("Executing the test case one");
  }
  @Test(priority=2, groups="func")
  public void two() {
	  System.out.println("Executing the test case two");
  }
  @Test(priority=3, groups="func")
  public void three() {
	  System.out.println("Executing the test case three");
  }
  @Test(priority=4, groups="func")
  public void four() {
	  System.out.println("Executing the test case four");
  }
}
