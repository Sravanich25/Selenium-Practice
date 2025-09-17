package handlings;

import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MultipleHandlingPrac2 {

	WebDriver driver;

	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
	}

	@Test
	public void MultipleHandlingTest() throws InterruptedException {
		// getting homwdriverId
		String homeId = driver.getWindowHandle();

		// identifying the web element which we need to act on and clicking on it
		driver.findElement(By.xpath("//img[contains(@src, 'img/google-play.png')]")).click();
		Thread.sleep(2000);

		// We are getting all the windowIds so we can switch to the next window
		Set<String> allIds = driver.getWindowHandles();

		// here we called iterator method to iterate the elements of set
		Iterator<String> it = allIds.iterator();

		// here we are checking whether we have next window or not
		while (it.hasNext()) {
			// if we have then we are storing that windowId in string
			String nextId = it.next();
			// now we are switching the window based upon the Id we got and getting the
			// title of that window
			String title = driver.switchTo().window(nextId).getTitle();
			// loop should come out when the window title is equal to given title
			if (title.equals("Not Found")) {
				break;
			}
		}
		driver.findElement(By.xpath("//input[@type = 'text']")).sendKeys("selenium");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type = 'submit']")).click();
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.close();
		driver.switchTo().window(homeId);
	}

	@AfterTest
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}
}
