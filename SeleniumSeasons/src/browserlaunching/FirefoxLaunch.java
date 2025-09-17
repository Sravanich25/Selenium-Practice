package browserlaunching;

import org.openqa.selenium.firefox.FirefoxDriver;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class FirefoxLaunch {

	public static void main(String[] args) {
		
		//WebDriverManager.firefoxdriver().setup();
		//System.setProperty("webdriver.gecko.driver", "D:\\Selenium jars\\geckodriver-v0.34.0-win64\\geckodriver.exe");
		
		new FirefoxDriver();
		

	}

}
