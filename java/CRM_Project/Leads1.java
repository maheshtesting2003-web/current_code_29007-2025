package CRM_Project;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import base_utility.Baseclass1;
import object_repository.Homepage;
import object_repository.LeadsPage;
import object_repository.Loginpage;

public class Leads1 extends Baseclass1 {

	@Test
	
	public  void createleadtest() throws InterruptedException {		

		
		//  open the Browser 

       //  login 

	
		Homepage hp = new Homepage(driver);

		hp.getleadlink().click();
		
		LeadsPage leadsPage = new LeadsPage(driver);
		leadsPage.getAddLeadBtn().click();
		leadsPage.getFirstName().sendKeys("Manish");
		leadsPage.getLastName().sendKeys("ramesh");
		leadsPage.getCompany().sendKeys("Axis max life insurane pvt ltd");

//		WebElement LS = driver.findElement(By.name("leadsource"));
//		Select sel = new Select(LS);
//		sel.selectByVisibleText("Cold Call");
		
		
		WebElement LS = leadsPage.getLeadSource();
		Select sel = new Select(LS);
		sel.selectByVisibleText("Cold Call");
		
//		driver.findElement(By.name("email")).sendKeys("maheshsinghgariya2003@gmail.com");
//		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		leadsPage.getEmail().sendKeys("maheshsinghgariya2003@gmail.com");
		leadsPage.getSaveBtn().click();

		
		// close 
	
//		WebElement hower = driver.findElement(By.xpath("//img[@src=\"	themes/softed/images/user.PNG\"]"));
//        Actions act = new Actions(driver);
//        act.moveToElement(hower).build().perform();
//         driver.findElement(By.xpath("//a[@href=\"index.php?module=Users&action=Logout\"]")).click();
		
//		Actions act = new Actions(driver);
//		act.moveToElement(hp.getUserIcon()).build().perform();
//		hp.getLogoutLink().click();

		//  quit 
	}
}
