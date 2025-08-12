package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
	
	    @FindBy(xpath = "//input[@placeholder='Username']")
	    WebElement txt_username;

	    @FindBy(xpath = "//input[@placeholder='Password']")
	    WebElement txt_password;

	    @FindBy(xpath = "//button[normalize-space()='Login']")
	    WebElement button_login;
	    
	    @FindBy(xpath = "//span[text()='PIM']")
	    WebElement pimModule;
	    
	    @FindBy(xpath = "//a[text()='Add Employee']")
	    WebElement addEmployeeButton;
	    
	    @FindBy(xpath = "//input[@placeholder='First Name']")
	    WebElement firstNameField;

	    @FindBy(xpath = "//input[@placeholder='Last Name']")
	    WebElement lastNameField;

	    @FindBy(xpath = "//button[normalize-space()='Save']")
	    WebElement saveButton;
	    
	    @FindBy(xpath = "//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")
	    WebElement userDropdown;

	    @FindBy(xpath = "//a[normalize-space()='Logout']")
	    WebElement logoutButton;
	    
	    
	    public void addUsername(String user) {
	        txt_username.sendKeys(user);
	    }

	    public void addPassword(String pwd) {
	        txt_password.sendKeys(pwd);
	    }

	    public void clickLogin() {
	        button_login.click();
	    }
	    
	    public void goToPIM() {
	        pimModule.click();
	    }
	    
	    public void clickAddEmployee() {
	        addEmployeeButton.click();
	    }

	    public void addEmployee(String firstName, String lastName) {
	        firstNameField.clear();
	        firstNameField.sendKeys(firstName);
	        lastNameField.clear();
	        lastNameField.sendKeys(lastName);
	        saveButton.click();
	    }
	    
	    public void logout() {
	        userDropdown.click();
	        logoutButton.click();
	    }
}
