package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MouseHoverAss2 {

WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://selenium-prd.firebaseapp.com/");
	  driver.findElement(By.xpath("//input[@id ='email_field']")).sendKeys("admin123@gmail.com");
	  driver.findElement(By.xpath("//input[@id ='password_field']")).sendKeys("admin123");
	  driver.findElement(By.xpath("//button[text() = 'Login to Account']")).click();
	}
    
	@Test
	public void mouseHoveringTest() throws InterruptedException 
	{
		Actions a = new Actions(driver);
		Thread.sleep(3000);
//a.moveToElement(driver.findElement(By.xpath("(//div[@class = 'dropdown'])[2]"))).click(driver.findElement(By.xpath("//a[text() = 'Double Click']"))).build().perform();
//Thread.sleep(3000);
//a.moveToElement(driver.findElement(By.xpath("(//div[@class = 'dropdown'])[2]"))).click(driver.findElement(By.xpath("//a[text() = 'Double Click']"))).build().perform();
//Thread.sleep(3000);
//a.moveToElement(driver.findElement(By.xpath("//button[contains(text(), 'Intractions')]"))).click(driver.findElement(By.xpath("//a[text() = 'Double Click']"))).build().perform();
//Thread.sleep(3000);
//a.moveToElement(driver.findElement(By.xpath("//button[contains(text(), 'Intractions')]"))).click(driver.findElement(By.xpath("//a[text() = 'Double Click']"))).build().perform();
//Thread.sleep(3000);
		a.moveToElement(driver.findElement(By.xpath("(//button[@class='dropbtn']/parent::div[@class ='dropdown'])[2]"))).click(driver.findElement(By.xpath("//a[text() = 'Double Click']"))).build().perform();
		Thread.sleep(3000);
		a.moveToElement(driver.findElement(By.xpath("(//button[@class='dropbtn']/parent::div[@class ='dropdown'])[2]"))).click(driver.findElement(By.xpath("//a[text() = 'Double Click']"))).build().perform();
		Thread.sleep(3000);
	}
	
    @AfterTest
    public void teardown() 
	{
		driver.quit();
	}
	
	
}

