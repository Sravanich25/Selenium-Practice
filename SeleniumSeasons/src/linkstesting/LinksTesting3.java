package linkstesting;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinksTesting3 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		WebElement block= driver.findElement(By.xpath("//div[text()='Make Money with Us']/parent::div"));
	   List<WebElement> al = block.findElements(By.tagName("a"));
	   System.out.println("Total no of links:"+al.size());
	   for(int i=0;i<al.size();i++) 
	   {
		   System.out.println(al.get(i).getText());
		   al.get(i).click();
		   Thread.sleep(3000);
		   System.out.println(driver.getCurrentUrl());
		   System.out.println("-----------------------------------------------");
		   driver.navigate().back();
	   }
	   driver.quit();
	}

}
