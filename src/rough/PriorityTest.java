package rough;

import org.testng.annotations.Test;

public class PriorityTest {
  @Test(priority=1)
  public void one() {
	  System.out.println("Executing the test case one");
  }
  @Test(priority=2)
  public void two() {
	  System.out.println("Executing the test case two");
  }
  @Test(priority=3)
  public void three() {
	  System.out.println("Executing the test case three");
  }
  @Test(priority=4)
  public void four() {
	  System.out.println("Executing the test case four");
  }
}
