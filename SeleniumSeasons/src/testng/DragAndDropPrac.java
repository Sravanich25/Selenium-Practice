package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragAndDropPrac {
	
	  WebDriver driver;
		
		@BeforeTest
		    public void setUp() throws InterruptedException {
			driver = new ChromeDriver();
			driver.get("https://selenium-prd.firebaseapp.com/");
			driver.manage().window().maximize();
		}
		
		@Test
		public void DragAndDropPracTest() throws InterruptedException {
				driver.findElement(By.xpath("//input[@id='email_field']")).sendKeys("admin123@gmail.com");
				driver.findElement(By.xpath("//input[@id='password_field']")).sendKeys("admin123");
				driver.findElement(By.xpath("//div[@id='login_div']/child::button")).click();
				Thread.sleep(5000);
				Actions action = new Actions(driver);
				action.moveToElement(driver.findElement(By.xpath("//div[@class='dropdown'][2]")))
				.click(driver.findElement(By.xpath("//a[text()='Drag & Drop']")))
				.build()
				.perform();
				action.dragAndDrop(driver.findElement(By.xpath("//img[@id='drag1']")), driver.findElement(By.xpath("(//div[@id='div1'])[1]"))).perform();
		        Thread.sleep(3000);
		        action.dragAndDrop(driver.findElement(By.xpath("//img[@id='drag1']")), driver.findElement(By.xpath("(//div[@id='div1'])[2]"))).perform();
		}
		

        @AfterTest
          public void tearDown() {
	          driver.quit();
}
        
}

		
