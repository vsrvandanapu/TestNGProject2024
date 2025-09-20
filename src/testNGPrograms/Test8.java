package testNGPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Test8 {
	@Parameters({ "uName", "pwd" })
	@Test
	public void login(String uName, String passwd) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://login.salesforce.com/?locale=in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.cssSelector("input#username")).sendKeys(uName);
		driver.findElement(By.cssSelector("input#password")).sendKeys(passwd);
		driver.findElement(By.cssSelector("input#Login")).click();

	}

}
