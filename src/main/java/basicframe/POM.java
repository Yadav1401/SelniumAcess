package basicframe;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM {

	
	
private	WebDriver d;

POM(WebDriver d)
{
	this.d=d;
	PageFactory.initElements(d, this);
}


//@FindBy is predefined annotations from org.openqa.selenium package
//it is used to control flow of execution

    @FindBy (xpath="//input[@name='username']")
	WebElement username;
	
	@FindBy (xpath="//input[@name='password']")
    WebElement password;
    
	@FindBy (xpath="//button[contains(.,'Login')]")
	WebElement login;
    
    @FindBy (xpath="//a[contains(.,'PIM')]")
	WebElement pIM;
    
    @FindBy (xpath="//button[contains(.,'Add')]")
    WebElement add;
    
    @FindBy (css="input[type='file']")
    WebElement imageupload;
    
    @FindBy (xpath="//input[@name='firstName']")
    WebElement FirstName;
	
    @FindBy (xpath="//input[@name='middleName']")
	WebElement MiddleName;
	
    @FindBy (xpath="//input[@name='lastName']")
    WebElement LastName;
	
    @FindBy (xpath="//button[contains(.,'Save')]")
    WebElement Save;
	
}