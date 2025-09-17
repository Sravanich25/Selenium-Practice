package testng;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MouseHoverPrac {
	
    WebDriver driver;
	
	@BeforeTest
	    public void setUp() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://selenium-prd.firebaseapp.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void MouseHoverTest() throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@id='email_field']")).sendKeys("admin123@gmail.com");
		driver.findElement(By.xpath("//input[@id='password_field']")).sendKeys("admin123");
		driver.findElement(By.xpath("//div[@id='login_div']/child::button")).click();
		Thread.sleep(5000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//div[@class='dropdown'][2]")))
		.click(driver.findElement(By.xpath("//a[text()='Double Click']"))).pause(2000)
		.build().perform();
		action.moveToElement(driver.findElement(By.xpath("//div[@class='dropdown'][2]")))
		.click(driver.findElement(By.xpath("//a[text()='Double Click']"))).build().perform();
	}
	
	@AfterTest
	public void tearDown() {
		driver.close();
	}
		
}
