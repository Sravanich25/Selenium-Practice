package assignments;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AssIfElse {

	public static void main(String[] args) {
		
       System.out.println("Enter a browser name:");
		Scanner input = new Scanner(System.in);
		String browser = input.next();
		WebDriver driver;

		if (browser.equals("Chrome")) 
		{
			driver = new ChromeDriver();
			driver.quit();
		} 
		else if (browser.equals("Edge")) 
		{
			driver = new EdgeDriver();
			driver.quit();
		}
        else if (browser.equals("Firefox"))
        {
        	driver =new FirefoxDriver();
        	driver.quit();
		}
        else 
        {
        	System.out.println(" incorrect browser name");
        }
		
		input.close();

	}
}
