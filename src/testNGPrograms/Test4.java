package testNGPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Test4 {
	public static WebDriver driver;

	@Test(priority=1, description = "Validate application launching")
	public void startApp() {
		driver = new ChromeDriver();
		driver.get("https://login.salesforce.com/?locale=in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("The currnet Page title : " + driver.getTitle());
	}
	@Test(priority=2, description = "Validate login feature")
	public void loginToTheApp() {
		driver.findElement(By.cssSelector("input#username")).sendKeys("srinivas@cisolutions.com");
		driver.findElement(By.cssSelector("input#password")).sendKeys("Selenium@1");
		driver.findElement(By.cssSelector("input#Login")).click();
	}
	@Test(priority=3, description = "Validate logout feature")
	public void logout() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@id='userNav-arrow']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
	}
	@Test(priority=4, description = "Validate application close")
	public void closeApp() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}
}
