package com.automation.tests;

import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() throws Exception {

        LoginPage lp = new LoginPage(driver);
        lp.login("Admin", "admin123");
        
        Thread.sleep(10000); 

        System.out.println("Login Test Executed Successfully");
    }
}
