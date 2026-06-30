package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login_Page {

    private static final String Thred = null;

	WebDriver driver;
	 WebDriverWait wait;
	    Actions actions;

	    public Login_Page(WebDriver driver, WebDriverWait wait) {
	        this.driver = driver;
	        this.wait = wait;
	        this.actions = new Actions(driver);
	        PageFactory.initElements(driver, this);
	    } 
	 

    // Username
    @FindBy(xpath = "//input[@name=\"login_username\"]")
    private WebElement username;
    
    //Password
    @FindBy(xpath = "//input[@name=\"login_password\"]")
    private WebElement password;
    
    //submit button
    @FindBy(xpath = "//a[@id=\"common_login_btn\"]")
    private WebElement loginbutton;

    //enterotp
    @FindBy(xpath = "//input[@id=\"user_otp\"]")
    private  WebElement enterotp;
    
    //verifyotp
    @FindBy(xpath = "//a[text()='Verify Otp']")
    private WebElement verifyotp;
    
   
    
    public void enterusername(String user)
    {
    	username.sendKeys(user);
    }
    
    public void enterpassword(String pass)
    {
    	password.sendKeys(pass);
    }
    
    public void clickloginbutton()
    {
    	loginbutton.click();
    }
    
    public void enter_otp(String otp)
    {
    	//Thread.sleep(4000);
    	
    	enterotp.sendKeys(otp);
    }
    
    public void clickverifyotpbutton()
    {
    	verifyotp.click();
    }
    
}

   