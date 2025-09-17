package webdrivermethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethosPractice {

	public static void main(String[] args) {
		
	 WebDriver driver = new ChromeDriver();
	 
	 driver.manage().window().maximize();
	 
	 driver.get("https://adactinhotelapp.com/");
	 
	 System.out.println(driver.getTitle());
	 
	 driver.quit();

	}

}
