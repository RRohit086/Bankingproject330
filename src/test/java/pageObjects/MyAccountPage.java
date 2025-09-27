package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(xpath="//p[@class='smallText']") // //p[@class='smallText']
    WebElement msgheading;
	//p[@class='smallText']
   @FindBy(xpath="//a[normalize-space()='Log Out']") 
   WebElement btnlogout;
   
   public void clicklogout() {
	   btnlogout.click();
   }
   
  public boolean isMyaccountPageexist()
  {
	  try {
		  return (msgheading.isDisplayed());
	  }
	  catch(Exception e){
		  return false ;
	  }
  
	  
   }

}
