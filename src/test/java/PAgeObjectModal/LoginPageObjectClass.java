package PAgeObjectModal;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageObjectClass {

	WebDriver driver;
	
	//constructor
	LoginPageObjectClass (WebDriver driver ){
		
		this.driver = driver;
		
	}
	
	//locator
	By unameLoc = By.xpath("//input[@placeholder='Username']");
	By passLoc = By.xpath("//input[@placeholder='Password']");
	By loginButtonLoc = By.xpath("//button[normalize-space()='Login']");
	
	// action methods
	public void setUname(String userName) {
		driver.findElement(unameLoc).sendKeys(userName);
	}
	
	public void setPass(String password) {
		driver.findElement(passLoc).sendKeys(password);
	}
	
	public void clickLogin() {
		driver.findElement(loginButtonLoc).click();
	}
	
}
