package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragAndDropPrac2 {

	WebDriver driver;
	
	@BeforeTest
	    public void setUp() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void DropAndDropPrac2Test() throws InterruptedException {
		Actions action=new Actions(driver);
		driver.switchTo().frame(0);
		Thread.sleep(3000);
		action.dragAndDrop(driver.findElement(By.xpath("//div[@id='draggable']")), 
				driver.findElement(By.xpath("//div[@id='droppable']"))).build().perform();
		Thread.sleep(3000);
	}
	
	@AfterTest
    public void tearDown() {
        driver.quit();
}
}
