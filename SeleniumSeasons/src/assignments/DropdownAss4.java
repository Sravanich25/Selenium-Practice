package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownAss4 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ebay.com/");
		Thread.sleep(3000);
		WebElement wbe = driver.findElement(By.id("gh-cat"));
		Select sc = new Select(wbe);
		sc.selectByVisibleText("Music");
// value present between the option tag that should be given
		Thread.sleep(3000);
		driver.findElement(By.className("gh-search-button__label")).click();
		Thread.sleep(3000);
		System.out.println(driver.getTitle());
		driver.quit();

	}

}
