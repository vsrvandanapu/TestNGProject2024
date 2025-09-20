package testNGPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Test3 {
	public WebDriver driver;
	

	@Test
	public void login()  {

		driver.findElement(By.cssSelector("input#username")).sendKeys("srinivas@cisolutions.com");
		driver.findElement(By.cssSelector("input#password")).sendKeys("Selenium@1");
		driver.findElement(By.cssSelector("input#Login")).click();
		
	}
	@Test
	public void logout() throws InterruptedException {
	
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@id='userNav-arrow']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
	}
	@BeforeClass
	public void beforeClass() {
		driver = new ChromeDriver();
		driver.get("https://login.salesforce.com/?locale=in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@AfterClass
	public void afterClass() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
