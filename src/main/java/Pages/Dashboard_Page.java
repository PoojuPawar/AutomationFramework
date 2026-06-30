package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Dashboard_Page
{
	WebDriver driver;
	 Actions actions;
	  
	 //ExploreAllMfRanks
	 @FindBy (xpath = "//a[text()='Explore All MF Ranks'][1]") WebElement ExploreAllMfRanks;
	 
	 public Dashboard_Page(WebDriver driver)
	 {
		 this.driver = driver;
		 PageFactory.initElements(driver, this);
		 actions = new Actions(driver);
	 }
	 public void clickOnExploreAllRankMF() 
	 {
	     actions.moveToElement(ExploreAllMfRanks).click().perform();
	 
	}

}
