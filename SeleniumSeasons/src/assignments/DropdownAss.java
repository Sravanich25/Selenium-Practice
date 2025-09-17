package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropdownAss {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ebay.com/");
		Thread.sleep(3000);
		driver.findElement(By.id("gh-cat")).sendKeys("Music");
		Thread.sleep(3000);
		driver.findElement(By.className("gh-search-button__label")).click();
		System.out.println(driver.getTitle());
		driver.quit();

	}

}
