package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RightClickPrac2 {

WebDriver driver;
	
	@BeforeTest
	    public void setUp() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void RightClickPrac2Test() throws InterruptedException {
		Actions action = new Actions(driver);
		action.contextClick(driver.findElement(By.xpath("//span[text()='right click me']")))
		.pause(2000)
		.keyDown(Keys.DOWN)
		.pause(2000)
		.keyDown(Keys.DOWN)
		.pause(2000)
		.keyDown(Keys.ARROW_UP)
		.pause(2000)
		.keyDown(Keys.ENTER)
		.build()
		.perform();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
	}
	
	@AfterTest
    public void tearDown() {
        driver.quit();
}
}
