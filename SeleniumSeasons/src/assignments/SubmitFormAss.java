package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SubmitFormAss {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://adactinhotelapp.com/");
		Thread.sleep(3000);
		driver.findElement(By.linkText("New User Register Here")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("register_form")).submit();
		//driver.findElement(By.id("Submit")).click();
		Thread.sleep(3000);
		System.out.println(driver.getTitle());
		//System.out.println(driver.findElement(By.id("username_span")).getText());
		driver.quit();
		
	

	}

}
