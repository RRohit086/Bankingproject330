package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(xpath="//a[text()='Register']")
	WebElement resisterbutton ;
	@FindBy(xpath="//input[@name='username']")
	WebElement loginname;
	@FindBy(xpath="//input[@name='password']")
	WebElement pass;
	@FindBy(xpath="//input[@value='Log In']")
	WebElement loginbutton;
	
	@FindBy(xpath="//a[normalize-space()='Log Out']")
	WebElement logoutbutton;
	public void clickonregister() {
		resisterbutton.click();
	}
	public void enterusername(String username) {
		loginname.sendKeys(username);
	}
	public void enterpssword(String Password) {
		pass.sendKeys(Password);
	}
	public void clickonlogin() {
		loginbutton.click();
	}
	public void clickonlogout() {
		logoutbutton.click();
	}
	
}
