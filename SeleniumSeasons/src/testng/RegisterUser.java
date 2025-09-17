package testng;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RegisterUser {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test(priority=1)
	    public void RegisterUserTest() throws InterruptedException {
		String title = driver.getTitle();
		Assert.assertEquals("Automation Exercise", title);
		System.out.println(title);
		driver.findElement(By.xpath("//a[text()=' Signup / Login']")).click();
		driver.findElement(By.xpath("//h2[text()='New User Signup!']")).isDisplayed();
		driver.findElement(By.xpath("//input[@name = 'name']")).sendKeys("Joshna");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@name = 'email' and @data-qa ='signup-email']")).sendKeys("Joshana124@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Signup']")).click();
	}
	
		@Test(priority=2, dependsOnMethods="RegisterUserTest()")
		public void SignUp() throws InterruptedException {
		driver.findElement(By.xpath("//b[text() = 'Enter Account Information']")).isDisplayed();
		WebElement gender = driver.findElement(By.xpath("//input[@id = 'id_gender2']"));
		if(!gender.isSelected()) {
			gender.click();
		}
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id = 'name']")).clear();
		driver.findElement(By.xpath("//input[@id = 'name']")).sendKeys("Gyne");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id = 'password']")).sendKeys("Test1234");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//select[@id='days']")).sendKeys("12");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//select[@id='months']")).sendKeys("March");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//select[@id='years']")).sendKeys("2019");
		Thread.sleep(1000);
		WebElement SignUp = driver.findElement(By.xpath("//label[text()='Sign up for our newsletter!']"));
		if(!SignUp.isSelected()) {
			SignUp.click();
		}
		WebElement Receive = driver.findElement(By.xpath("//label[text()='Receive special offers from our partners!']"));
		if(!Receive.isSelected()) {
			Receive.click();
		}
	}
		
		@Test(priority=3, dependsOnMethods="SignUp()")
		public void CreateAccount() throws InterruptedException {
		driver.findElement(By.xpath("//input[@id='first_name']")).sendKeys("Joshna");
		driver.findElement(By.xpath("//input[@id='last_name']")).sendKeys("Baggam");
		driver.findElement(By.xpath("//input[@id='company']")).sendKeys("Wipro");
		driver.findElement(By.xpath("//input[@id='address1']")).sendKeys("Madhurawada");
		driver.findElement(By.xpath("//input[@id='address2']")).sendKeys("Vizag");
		WebElement country=driver.findElement(By.xpath("//select[@id='country']"));
		Select select= new Select(country);
		select.selectByVisibleText("Australia");
		Thread.sleep(1000);
		driver.findElement(By.id("state")).sendKeys("AP");
		Thread.sleep(1000);
		driver.findElement(By.id("city")).sendKeys("Vizag");
		Thread.sleep(1000);
		driver.findElement(By.id("zipcode")).sendKeys("530041");
		Thread.sleep(1000);
		driver.findElement(By.id("mobile_number")).sendKeys("64563476387847");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Create Account']")).click();
		Thread.sleep(1000);
	}
		
		@Test(priority=4)
		public void VerficationTest() throws InterruptedException {
			driver.findElement(By.xpath("//b[text() ='Account Created!']")).isDisplayed();
			driver.findElement(By.xpath("//a[text() ='Continue']")).click();
			String userName=driver.findElement(By.xpath("//a[text() =' Logged in as ']")).getText();
			System.out.println(userName);
			assertTrue(userName.contains("Gyne"));
			Thread.sleep(1000);
			driver.findElement(By.xpath("//a[text() =' Delete Account']")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//b[text() ='Account Deleted!']")).isDisplayed();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//a[text() ='Continue']")).click();
			Thread.sleep(1000);
		}
	
	
	@AfterTest
	public void tearDown() {
		driver.close();
	}
	

}
