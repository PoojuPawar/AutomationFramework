package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Login_Page_Mpin
{
	
	   public Login_Page_Mpin(WebDriver driver)
	   {
		  PageFactory.initElements(driver, this);
	   }
	
	    //username
	   @FindBy (xpath="//input[@name=\"mpin_client_id\"]") private WebElement Username;
	   
	   //Mpin
	   @FindBy (xpath="//input[@name=\"login_mpin\"]") private WebElement Mpin;
	
	   //Login with Mpin
	   @FindBy (xpath="//a[@id=\"mpin_login_btn\"]") private WebElement LoginWithMpin;
	   
	   public void Enter_Username(String user)
	   {
	      Username.sendKeys(user);
	   }
       
	   public void Enter_Mpin(String user)
	   {
		   Mpin.sendKeys(user);
	   }
	   
	   public void Click_Login_With_Mpin()
	   {
		   LoginWithMpin.click();
	   }
	   
}
