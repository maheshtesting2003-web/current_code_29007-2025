package base_utility;

import java.time.Duration;
import object_repository.Homepage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import object_repository.Loginpage;

public class Baseclass1 {

	
	public static  WebDriver  driver = null;
	
	@BeforeClass
	 public void open(){
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("http://localhost:8888");
	}
	
	@BeforeMethod
	
	public void login(){
		
		Loginpage lp = new Loginpage(driver);

		lp.getun().sendKeys("admin");
		lp.getpwd().sendKeys("manager");
		lp.getsubmitbutton().click();
	}
	
		
	@AfterMethod
	
	public void logout(){
		
	    Homepage hp = new Homepage(driver); 

		Actions act = new Actions(driver);
		act.moveToElement(hp.getUserIcon()).build().perform();
		hp.getLogoutLink().click();	
		
		
	}
	
	@AfterClass
	
	public void close(){
		
		driver.quit();

		
	}
	
		
		
		
		
	}
	
	
	
	
	

