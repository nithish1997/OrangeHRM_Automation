package testCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.LoginPage;

public class LoginTest {
	
	WebDriver driver;
	
	@BeforeClass
	    public void driversetup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));
	                              }

	 @Test
	    public void testValidLogin() throws Exception {
		 LoginPage lp = new LoginPage(driver);
	        lp.addUsername("Admin");
	        lp.addPassword("admin123");
	        lp.clickLogin();
	        Thread.sleep(3000);
	        lp.goToPIM();
	        Thread.sleep(3000);
	        lp.clickAddEmployee();
	        Thread.sleep(3000);
	        lp.addEmployee("Nithish", "Hegde");
	        Thread.sleep(3000);
	        lp.logout();
	        Thread.sleep(5000);
	        Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	                                  }
	 @AfterClass
	    public void tearDown() {
	        driver.quit();
	    }
                         }
