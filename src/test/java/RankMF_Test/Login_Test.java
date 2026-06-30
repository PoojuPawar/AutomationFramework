package RankMF_Test;

import java.util.Scanner;
import org.testng.annotations.Test;
import Base.Base_Test;
import Pages.Home_Page;
import Pages.Login_Page;
import Utility.DB_Utility_Class;

public class Login_Test extends Base_Test {

    @Test
    public void loginWithDBOtp() throws InterruptedException {
    	
    	Home_Page home=new Home_Page(driver);
    		home.clickOnLogin();
    		
        Login_Page login = new Login_Page(driver, wait);
        login.enterusername("DK38563");
        login.enterpassword("komal@1110");
        login.clickloginbutton();


        // DB connect
        DB_Utility_Class.connectDB();

        // wait for OTP generation
        Thread.sleep(8000);

        String otp = DB_Utility_Class.getLatestOTP("DK38563");
        System.out.println("Fetched OTP = " + otp);

        if (otp == null) {
            throw new RuntimeException("OTP not found in DB for client_id DK38563");
        }

        login.enter_otp(otp);
        login.clickverifyotpbutton();

        DB_Utility_Class.closeDB();
    }
}