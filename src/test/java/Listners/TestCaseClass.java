package Listners;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


//@Listeners(Listners.MyListnerClass.class) -- we can use this method to use listener in our class when do not have testNG.xml file
public class TestCaseClass {

	
		
		WebDriver driver;
		
		
		@BeforeTest
		void setUp() {
			
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); 
			}
		
		@Test(priority = 2)
		void logoTest() {
			
			Boolean value = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
			Assert.assertEquals(true, value);
			
		}
		
		@Test(priority = 3, dependsOnMethods = {"testUrl"})
		void dashboardTest() {
			Assert.assertEquals(driver.getTitle(), "OrangeHRM");
			
		}
		
		@Test(priority = 1)
		void testUrl() {
			
			Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			
		}
		
		@AfterTest
		void tearDown() {
			driver.quit();
		}


	
}
