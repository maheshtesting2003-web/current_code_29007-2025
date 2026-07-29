package testng_extra1;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo2Test {

	
	WebDriver driver = null;
	
	
	
	@Test(enabled =true)
	public void logintofb() throws InterruptedException{
		
		driver = new ChromeDriver();
		Assert.assertTrue(true);
		System.out.println("logged in Fb");
		driver.get("https://www.facebook.com/");
		Thread.sleep(1000);
		driver.quit();
		}
	
	
	
	@Test(invocationCount = 1)
	public void logintoInsta() throws InterruptedException{
        
		driver = new ChromeDriver();
		Assert.assertTrue(true);
		System.out.println("logged in insta");
		driver.get("https://www.instagram.com/");
		Thread.sleep(1000);
		driver.quit();
		
		
	}
	
	
	
}
