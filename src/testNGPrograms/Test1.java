package testNGPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Test1 {
	public WebDriver driver;
	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://login.salesforce.com/?locale=in");	
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test
	public void login() {
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("srinivas@cisolutions.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Selenium@1");
		driver.findElement(By.xpath("//input[@id='Login']")).click();
		
	}

	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(5000);
		driver.quit();
	}

}
