package rough;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TitlesTest {
  @Test
  public void validateTitle() {
	  String expTitle = "Google";
	  String actTitle = "Gmail";  // driver.getTitle()
	  Assert.assertEquals(actTitle, expTitle);
	  /*
	  if(expTitle.equals(actTitle)) {
		  System.out.println("Test case is Passed");
	  }else{
		  System.out.println("Test case is Failed");
	  }*/
  }
  
  @Test
  public void wikiTest() {
	  System.out.println("Executing the wiki test..");
  }
}
