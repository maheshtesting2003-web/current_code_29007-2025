package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeadsPage {

    @FindBy(xpath = "//img[@src=\"themes/softed/images/btnL3Add.gif\"]")
    public WebElement addLeadBtn;

    public WebElement getAddLeadBtn(){
        return addLeadBtn;
    }

    @FindBy(name = "firstname")
    public WebElement firstName;

    public WebElement getFirstName(){
        return firstName;
    }

    @FindBy(name = "lastname")
    public WebElement lastName;

    public WebElement getLastName(){
        return lastName;
    }

    @FindBy(name = "company")
    public WebElement company;

    public WebElement getCompany(){
        return company;
    }

    @FindBy(name = "leadsource")
    public WebElement leadSource;

    public WebElement getLeadSource(){
        return leadSource;
    }

    @FindBy(name = "email")
    public WebElement email;

    public WebElement getEmail(){
        return email;
    }

    @FindBy(xpath = "//input[@title='Save [Alt+S]']")
    public WebElement saveBtn;

    public WebElement getSaveBtn(){
        return saveBtn;
    }

    public LeadsPage(WebDriver driver){
        PageFactory.initElements(driver, this);
    }
}