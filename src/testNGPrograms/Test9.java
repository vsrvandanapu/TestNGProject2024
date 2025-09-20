package testNGPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Test9 {
	public static WebDriver driver;
	@Parameters({"browserName", "uName", "pwd" })
	@Test
	public void login(String browserName, String uName, String passwd) {
		if(browserName.equals("chrome")) {
			driver = new ChromeDriver();
		}else if(browserName.equals("ff")) {
			driver = new FirefoxDriver();
		}else if(browserName.equals("edge")) {
			driver = new EdgeDriver();
		}
		
		driver.get("https://login.salesforce.com/?locale=in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.cssSelector("input#username")).sendKeys("srinivas@cisolutions.com");
		driver.findElement(By.cssSelector("input#password")).sendKeys("Selenium@1");
		driver.findElement(By.cssSelector("input#Login")).click();

	}

}
