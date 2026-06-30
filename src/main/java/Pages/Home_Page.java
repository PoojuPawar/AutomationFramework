package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_Page 
{
	
 WebDriver driver;
 Actions actions;
  
 //logintab
 @FindBy (xpath = "(//li[contains(@class,'loginTab')])[1]") WebElement logintab;
 
 public Home_Page(WebDriver driver)
 {
	 this.driver = driver;
	 PageFactory.initElements(driver, this);
	 actions = new Actions(driver);
 }
 public void clickOnLogin() {
     actions.moveToElement(logintab).click().perform();
 
}
}