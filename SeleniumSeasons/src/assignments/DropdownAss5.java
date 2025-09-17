package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropdownAss5 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		driver.findElement(By.linkText("Create new account")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("day")).sendKeys("11");
	    driver.findElement(By.id("month")).sendKeys("oct");
		driver.findElement(By.id("year")).sendKeys("2000");
		Thread.sleep(3000);
		driver.quit();
		
		

	}

}
