package seleniumpractice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectPractice {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Create new account")).click();
		Thread.sleep(3000);
		WebElement drop = driver.findElement(By.id("day"));
		Select sl = new Select(drop);
		sl.selectByIndex(28);
		Thread.sleep(3000);
		WebElement drop2 = driver.findElement(By.id("month"));
		Select s2 = new Select(drop2);
		s2.selectByValue("10");
		Thread.sleep(3000);
		WebElement drop3 = driver.findElement(By.id("year"));
		Select s3 = new Select(drop3);
		s3.selectByVisibleText("2000");
		Thread.sleep(3000);
		s3.selectByVisibleText("1995");
		
		driver.quit();

	}

}
