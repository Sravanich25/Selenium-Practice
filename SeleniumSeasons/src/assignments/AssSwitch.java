package assignments;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AssSwitch {

	public static void main(String[] args) {
		
       System.out.println("Enter a browser name:");
		Scanner input = new Scanner(System.in);
		String browser = input.next();
		WebDriver driver;

		switch(browser){
		case "chrome":
			driver = new ChromeDriver();
			driver.quit();
			break;
		case "Edge":
			driver = new EdgeDriver();
			driver.quit();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			driver.quit();
			break;
		default:
			System.out.println("Incorrect browser choice");
			}
		input.close();
	}
}
