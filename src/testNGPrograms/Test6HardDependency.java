package testNGPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test6HardDependency {
	public static WebDriver driver;

	/*
	 Hard dependencies. All the methods you depend on must have run and succeeded for you to run. 
	 If at least one failure occurred in your dependencies, you will not be invoked and marked as a SKIP in the report.
	 */
	@Test()
	public void startApp() {
		driver = new ChromeDriver();
		driver.get("https://login.salesforce.com/?locale=in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String expTitle = "Salesforce";
		String actTitle = driver.getTitle();
		System.out.println("The currnet Page title : " + actTitle);
		Assert.assertEquals(actTitle, expTitle);
	}
	@Test(dependsOnMethods = "startApp")
	public void loginToTheApp() {
		driver.findElement(By.cssSelector("input#username")).sendKeys("srinivas@cisolutions.com");
		driver.findElement(By.cssSelector("input#password")).sendKeys("Selenium@1");
		driver.findElement(By.cssSelector("input#Login")).click();
	}
	@Test(dependsOnMethods = "loginToTheApp")
	public void logout() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@id='userNav-arrow']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
	}
	@Test(dependsOnMethods = "logout")
	public void closeApp() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}
}
