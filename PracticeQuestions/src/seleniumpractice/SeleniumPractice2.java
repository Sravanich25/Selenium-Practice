package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumPractice2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.id("user-name")).sendKeys("standard_user");
//		Thread.sleep(3000);
//		driver.findElement(By.id("password")).sendKeys("secret_sauce");
//		Thread.sleep(3000);
		driver.findElement(By.id("login-button")).click();
		driver.findElement(By.className("error-button")).isDisplayed();
		System.out.println(driver.findElement(By.className("error-button")).getText());
		driver.quit();
		

	}

}
