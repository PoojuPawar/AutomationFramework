package RankMF_Test;

import java.util.Scanner;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base_Test;
import Pages.Add_To_Cart_Popup;
import Pages.Dashboard_Page;
import Pages.Explore_Page;
import Pages.Home_Page;
import Pages.Login_Page;
import Pages.Login_Page_Mpin;

public class Login_Test_1 extends Base_Test
{

         @Test
         public void loginWithMpin() throws InterruptedException
        {
    	
    	    Home_Page home=new Home_Page(driver);
    		home.clickOnLogin();
    		
    		Login_Page_Mpin login=new Login_Page_Mpin(driver);
    	    login.Enter_Username("DK38563");
    	    login.Enter_Mpin("123567");
    	    login.Click_Login_With_Mpin();
          }
        
//        Login_Page login = new Login_Page(driver, wait);
//        login.enterusername("DK38563");
//        login.enterpassword("komal@1110");
//        login.clickloginbutton();
//        Thread.sleep(20000);
//        System.out.println("Please enter OTP received on mobile:");
//
//        Scanner sc = new Scanner(System.in);
//        String otp = sc.nextLine();
//
//        login.enter_otp(otp);
//      login.clickverifyotpbutton();
    
       
        @Test(dependsOnMethods = "loginWithMpin")
        public void verifyExploreNavigation()
        {
        Dashboard_Page dashboard=new Dashboard_Page(driver);
        dashboard.clickOnExploreAllRankMF();
        }
        
        @Test(dependsOnMethods = "verifyExploreNavigation")
        public void verifynavdate()
        {
            Explore_Page ep = new Explore_Page(driver);

            String navDate = ep.getNavDate();

            System.out.println("NAV Date = " + navDate);
        }
        
        @Test(dependsOnMethods="verifynavdate")
        public void verifySchemeCount() throws InterruptedException
        {
            Explore_Page ep = new Explore_Page(driver);

            ep.removeEquityFilter();

            Thread.sleep(5000);

            String count = ep.getSchemeCount();

            System.out.println("Scheme Count = " + count);
        }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
//        @Test(dependsOnMethods = "verifynavdate")
//        public void verifyCartPopup() 
//        {
//        Explore_Page addtocart=new Explore_Page(driver);
//        addtocart.clickOnAddToCartIcon();
//        }
//        
//        @Test(dependsOnMethods = "verifyCartPopup")
//        public void verifyAddToCart() throws InterruptedException
//        {
//        Add_To_Cart_Popup addtocartbutton=new Add_To_Cart_Popup(driver);
//        
//        addtocartbutton.enterlumpsumamount("5000");
//        Thread.sleep(5000);
//        addtocartbutton.ClickOnAddToCartButton();
//
//        Assert.assertEquals(
//        		addtocartbutton.getAmountErrorMessage(),
//            "Amount should be multiple of undefined"
//        );
//        }
}
        
//        @Test(dependsOnMethods = "verifyAddToCart")
//        public void verifyProceedFromExplorePage()
//        {
//        	
//        	   Explore_Page explore = new Explore_Page(driver);
//        	   explore.clickonproceedbutton();
//        }
//        }

        
   

