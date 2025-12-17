package PAgeObjectModal;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageObjectClassUsingPageFactory {
	
	WebDriver driver;

	LoginPageObjectClassUsingPageFactory (WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//locator and finding element(action methods)
	@FindBy(xpath="//input[@placeholder='Username']") WebElement uname; 
	@FindBy(xpath="//input[@placeholder='Password']") WebElement pass; 

	@FindBy(xpath="//button[normalize-space()='Login']") WebElement login; 

	//action
	public void setUname(String userName) {
		uname.sendKeys(userName);
	}
	
	public void setPass(String password) {
		pass.sendKeys(password);
	}
	
	public void clickLogin() {
		login.click();
	} 	
	
	
}
