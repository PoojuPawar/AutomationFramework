package Pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Add_To_Cart_Popup 
{
	WebDriver driver;
	@FindBy (xpath="//input[@id=\"lumpsum_amount\"]") WebElement enteramount;
	
	@FindBy(xpath = "//span[@class=\"error lumpsum_amount_error\"]")
	WebElement amountError;
	
	@FindBy (xpath = "//button[@id=\"add-btn-lumpsum\"]") private WebElement addtocartbutton;
	
	public Add_To_Cart_Popup (WebDriver driver)
	{
		this.driver =driver;
		PageFactory.initElements(driver, this);
	}
	
	public void enterlumpsumamount(String amount)
	{
		 enteramount.click();
		 enteramount.sendKeys(Keys.CONTROL + "a");
		 enteramount.sendKeys(Keys.DELETE);
		 enteramount.sendKeys(amount);
	}
	
	public String getAmountErrorMessage()
	{
	    return amountError.getText();
	}
	
	public void ClickOnAddToCartButton()
	{
		addtocartbutton.click();
	}

}
