package linkstesting;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinksTesting1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
		driver.manage().window().maximize();
	    List<WebElement> al = driver.findElements(By.tagName("a"));
	    Thread.sleep(1000);
	    System.out.println("Total no of links:"+al.size());
	    for(WebElement temp: al) 
	    {
	    	System.out.println(temp.getText());
	    	temp.click();
	    	Thread.sleep(3000);
	    	System.out.println(driver.getCurrentUrl());
	    	System.out.println("----------------------------------------------");
	    	driver.navigate().back();
	    }
         driver.quit();
	}

}
