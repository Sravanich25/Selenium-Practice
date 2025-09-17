package handlings;

import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MultipleHandlingPrac {

	WebDriver driver;

	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
	}

	String nextId = null;

	@Test
	public void MultipleHandlingTest() throws InterruptedException {
        String homeId = driver.getWindowHandle();
         driver.findElement(By.xpath("//img[contains(@src, 'img/google-play.png')]")).click();
		Thread.sleep(2000);
		 driver.findElement(By.xpath("//img[@src = 'img/ios-button.png']")).click();
		 Set<String> allIds = driver.getWindowHandles();
         Iterator<String> it = allIds.iterator();
         while (it.hasNext()) {
        	 nextId = it.next();
        	 String title = driver.switchTo().window(nextId).getTitle();
        	 System.out.println(title);
        	 if (title.equals("Not Found")) {
				break;
			}
     
		}
         System.out.println(nextId);
//		driver.findElement(By.xpath("//input[@type = 'text']")).sendKeys("selenium");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//input[@type = 'submit']")).click();
//		Thread.sleep(2000);
//		driver.navigate().back();
//		Thread.sleep(2000);
//		driver.close();
//		String title2 = driver.switchTo().window(nextId).getTitle();
//		if(title2.equals("TestFlight - Apple")) {
//		driver.findElement(By.xpath("//a[text() ='Mac']")).click();
//		Thread.sleep(2000);
//		driver.navigate().back();
//		Thread.sleep(2000);
//		driver.close();
// 	}
		driver.switchTo().window(homeId);
		
	}

	@AfterTest
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}
}
