package assignments;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;

public class Sample {

	
	public static void switchWindow(WebDriver driver) {
		Set<String> allWindowIds = driver.getWindowHandles();
		Iterator<String> it=allWindowIds.iterator();
		while(it.hasNext())
		{
			String title = driver.switchTo().window(it.next()).getTitle();
//			if(title.equals(title1)) {
//				break;
//			}
			System.out.println(title);
			System.out.println(driver.getCurrentUrl());
			System.out.println("--------------------------------------");
		}
		
		driver.close();
	}
}
