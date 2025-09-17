package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownAss2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ebay.com/");
		Thread.sleep(3000);
		WebElement wbe = driver.findElement(By.id("gh-cat"));
		
	/*As Select constructor has Web element as a parameter 
	 * and find element returns web element 
		hence we are retrieving value and passing in the select constructor  */ 
		
		Select sc = new Select(wbe);
		sc.selectByIndex(22);
		Thread.sleep(3000);
		driver.findElement(By.className("gh-search-button__label")).click();
		Thread.sleep(3000);
		System.out.println(driver.getTitle());
		driver.quit();

	}

}
