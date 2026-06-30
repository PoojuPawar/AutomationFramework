package Pages;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Explore_Page 
{
	WebDriver driver;
	 Actions actions;
	  
	 //verify nav date and value
	 @FindBy(xpath = "//div[@class='nav-date'][1]")
	 private WebElement firstSchemeNav;
	 
	 //remove equity
	 @FindBy(xpath="//input[@class='asset_code filter_data'][1]")
	 private WebElement equityCheckbox;
	 
	 //scheme count
	 @FindBy(xpath="//*//a[@title='Scheme Count']")
	 private WebElement schemeCount;
	 
//	 //ExploreAllMfRanks
//	 @FindBy (xpath = "//button[@class=\"btn-add-to-cart add_to_cart\"][1]") private WebElement Add_to_cart;
//	 
//	 @FindBy (xpath = "//a[@class=\"btn-proceed cart-proceed-btn\"]") private WebElement proceedbutton;
//	 
	 public Explore_Page(WebDriver driver)
	 {
		 this.driver = driver;
		 PageFactory.initElements(driver, this);
		 actions = new Actions(driver);
	 }
	
	 public String getNavDate()
	 {
	     String navText = firstSchemeNav.getText();

	     Pattern pattern = Pattern.compile("\\d{2}/\\d{2}/\\d{4}");

	     Matcher matcher =
	             pattern.matcher(navText);

	     if(matcher.find())
	     {
	         return matcher.group();
	     }

	     return "";
	 }
	 
	 public void removeEquityFilter()
	 {
	     if(equityCheckbox.isSelected())
	     {
	         equityCheckbox.click();
	     }
	 }
	 
	 public String getSchemeCount()
	 {
	     return schemeCount.getText();
	 }
	
	 
//	 public void clickOnAddToCartIcon()
//	 {
//		 actions.moveToElement(Add_to_cart).click().perform();
//		
//	 }
//	 
//	 public void clickonproceedbutton() 
//	 {
//		 
//		 proceedbutton.click();
//	 }

}
