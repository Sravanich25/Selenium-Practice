package assignments;
import java.util.Scanner;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Example1 {

	public static void main(String[] args) {

		System.out.println("Enter the browser you wish to launch ");
		
		Scanner input=new Scanner(System.in);
		
		String browserName=input.next();
		
		if(browserName.equalsIgnoreCase("chrome"))
		{
			ChromeDriver driver = new ChromeDriver();
			driver.quit();;
		}
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			FirefoxDriver driver =	new FirefoxDriver();
			driver.quit();
		}
		else if(browserName.equalsIgnoreCase("edge"))
		{
			EdgeDriver driver =	new EdgeDriver();
			driver.quit();
		}
		else
		{
			System.out.println("Invalid browser choice..");
		}

		input.close();
	}

}

