package handlings;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import assignments.Sample;

public class Irctc {

	WebDriver driver;

	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.irctc.co.in/nget/train-search");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,3000)");
	}

	@Test
	public void IrctcMultipleHandlingTest() throws InterruptedException {
		String homeId = driver.getWindowHandle();
		WebElement block = driver.findElement(By.xpath("//div[@class = 'text-center hidden-xs footer-icons']"));
		List<WebElement> allLinks = block.findElements(By.tagName("a"));
		System.out.println(allLinks.size());
		try {
		for(int i =0;i<allLinks.size();i++) {
			//  System.out.println(allLinks.get(i).getText());
			   allLinks.get(i).click();
			   Sample.switchWindow(driver);
			   driver.switchTo().window(homeId);
		}
		}
		catch(Exception e){
			System.out.println(e.getMessage());
		}
	}

 @AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}
}
