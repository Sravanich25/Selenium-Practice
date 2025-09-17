package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class EmiCalculatorAss {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://emicalculator.net/");
	}

	@Test
	public void emiCalculator() throws InterruptedException 
	{
		Actions a = new Actions(driver);
		a.dragAndDropBy(driver.findElement
				(By.xpath("//div[@id = 'loanamountslider']/child::span[@class = 'ui-slider-handle ui-corner-all ui-state-default']")), 80, 0)
		                           .build().perform();
		Thread.sleep(5000);
		a.dragAndDropBy(driver.findElement
				(By.xpath("//div[@id = 'loaninterestslider']/child::span[@class = 'ui-slider-handle ui-corner-all ui-state-default']")), 155, 0)
		                           .build().perform();
		Thread.sleep(4000);
		a.dragAndDropBy(driver.findElement
				(By.xpath("//div[@id='loantermslider']/child::span[@class ='ui-slider-handle ui-corner-all ui-state-default']")), -105, 0)
		                           .build().perform();
		Thread.sleep(4000);
	}
	
   @AfterTest
    public void teardown() 
  {
	driver.quit();
  }

}
















