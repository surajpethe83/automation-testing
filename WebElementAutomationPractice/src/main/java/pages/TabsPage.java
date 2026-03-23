package pages;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TabsPage {

    private WebDriver driver;

    @FindBy(xpath="//input[@placeholder='First Name']")
    WebElement firstName;
  
    public void enterFirstName() {
    	firstName.sendKeys("Suraj");;
    }
  
    @FindBy(xpath="//input[@placeholder='Last Name']")
    WebElement lastName;
    
    public void enterLastName() {
    	lastName.sendKeys("pethe");
    }
  
    @FindBy(xpath="//textarea[@ng-model='Adress']")
    WebElement address;    
    
    public void enterAddress() {
    	address.sendKeys("Sr. no. 110 Ramtekdi, Hadapsar...");
    }
    
    @FindBy(xpath="//input[@type='email']")
    WebElement email;    
    
    public void enterEmail() {
    	email.sendKeys("surajpethe13@gmail.com");
    }
    
    
  
    
    @FindBy(xpath="//input[@type='tel']")
    WebElement telephone;    
    
    public void enterTelephone() {
    	telephone.sendKeys("8552882856");
    }
    
    
    
  
  
    @FindBy(xpath="//input[@value='Male']")
    WebElement gender;    
    
    public void enterGender() {
    	gender.click();;
    }
      
  
    
    @FindBy(xpath="//input[@id='checkbox1']")
    WebElement hoobie1;    
    
    public void enterhoobie1() {
    	hoobie1.click();;
    }
    
  
    @FindBy(xpath="//input[@id='checkbox2']")
    WebElement hoobie2;    
    
    public void enterhoobie2() {
    	hoobie2.click();;
    }
    
    
    @FindBy(xpath="//div[@id='msdd']")
    WebElement langDropDown;    
    
    public void enterlangDropDown() {
    	langDropDown.click();;
    }
    
    @FindBy(xpath="//a[text()='English']")
    WebElement selectLang;    
    
    public void enterSelectLang() {
    	selectLang.click();;
    }
  
  


    
    
    
    public TabsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


}
