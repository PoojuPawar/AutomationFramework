package Utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DB_Utility_Class {

    private static Connection con;
    private static Statement stmt;

    // DB Connection
    public static void connectDB() {
        try {
            String url = "https://dbadminer.sam-co.in/adminer/adminer.php?server=192.168.5.100";
            String user = "ravindra.chavan@rankmf.com";
            String pass = "aEwds38sDdw";

            con = DriverManager.getConnection(url, user, pass);
            stmt = con.createStatement();

            System.out.println("DB Connected Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Fetch Latest OTP using client_id
    public static String getLatestOTP(String client_id) {
        String otp = null;
        try {
        	String query =
        		    "SELECT otp FROM mf_otp " +
        		    "WHERE client_id = '" + client_id + "' " +
        		    "AND otp IS NOT NULL " +
        		    "ORDER BY id DESC LIMIT 1";
            
//            String query =
//            	    "SELECT otp FROM mf_otp " +
//            	    "WHERE client_id = '" + client_id + "' " +
//            	    "ORDER BY date_created DESC LIMIT 1";
//
//            	System.out.println("Executing Query: " + query);
            

            ResultSet rs = stmt.executeQuery(query);

            if (rs.next()) {
                otp = rs.getString("otp");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return otp;
    }

    // Close DB
    public static void closeDB() {
        try {
            if (con != null) {
                con.close();
                System.out.println("DB Connection Closed");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

//DB URL      : https://dbadminer.sam-co.in/adminer/adminer.php?server=192.168.5.100
//Username    : ravindra.chavan@rankmf.com
//Password    : aEwds38sDdw
//OTP Table   : mf_otp
//OTP Column  : otp
//client_id  : DK38563