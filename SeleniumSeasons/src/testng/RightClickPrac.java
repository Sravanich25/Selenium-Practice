package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RightClickPrac {

WebDriver driver;
	
	@BeforeTest
	    public void setUp() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void RightClickPracTest() throws InterruptedException {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//span[text()='right click me']"))).contextClick()
		.moveToElement(driver.findElement(By.xpath("//span[text()='Copy']")))
		.click()
		.build()
		.perform();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		//action.contextClick();
		Thread.sleep(3000);
		
		
	}
	
	@AfterTest
    public void tearDown() {
        driver.quit();
}
}
