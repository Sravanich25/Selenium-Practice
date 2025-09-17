package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DoubleClickPrac {

	WebDriver driver;
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://selenium-prd.firebaseapp.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void DoubleClickPracTest() throws InterruptedException {
		
		driver.findElement(By.xpath("//input[@id='email_field']")).sendKeys("admin123@gmail.com");
		driver.findElement(By.xpath("//input[@id='password_field']")).sendKeys("admin123");
		driver.findElement(By.xpath("//div[@id='login_div']/child::button")).click();
		Thread.sleep(5000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("(//button[@class='dropbtn'])[2]")))
		.moveToElement(driver.findElement(By.xpath("//a[text()='Double Click']"))).click()
		.build().perform();
		Thread.sleep(2000);
		action.moveToElement(driver.findElement(By.xpath("(//button[@class='dropbtn'])[2]")))
		.moveToElement(driver.findElement(By.xpath("//a[text()='Double Click']"))).click()
		.build().perform();
		Thread.sleep(2000);
		action.doubleClick(driver.findElement(By.xpath("//button[text()='Double Click']"))).perform();
		
		for(int i=0; i<5;i++) {
			action.doubleClick(driver.findElement(By.xpath("//button[text()='Double Click']"))).perform();
		}
	}
	
	@AfterTest
	public void tearDown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.quit();
	}
	
	
	
}
