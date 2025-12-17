package PAgeObjectModal;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTest {
	
	WebDriver driver;

	@BeforeTest
	void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	}
	
	@Test
	void loginTest() {	
		LoginPageObjectClassUsingPageFactory lp = new LoginPageObjectClassUsingPageFactory(driver);
		lp.setUname("Admin");
		lp.setPass("Admin");
		lp.clickLogin();
		
	}
	
	@AfterTest
	void tearDown() {
		driver.quit();
		
	}
}
