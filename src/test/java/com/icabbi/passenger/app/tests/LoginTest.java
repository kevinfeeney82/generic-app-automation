package com.icabbi.passenger.app.tests;

import com.icabbi.passenger.app.base.BaseTest;
import com.icabbi.passenger.app.pages.home.HomePageFactory;
import com.icabbi.passenger.app.pages.home.IHomePage;
import com.icabbi.passenger.app.pages.login.ILoginFlow;
import com.icabbi.passenger.app.pages.login.LoginPageFactory;
import org.testng.annotations.Test;

import static org.junit.Assert.assertTrue;


public class LoginTest extends BaseTest {
    @Test(retryAnalyzer = BaseTest.class)
    public void LoginNewUser() throws InterruptedException {
        ILoginFlow loginFlow = LoginPageFactory.getLoginFlow(driver);
        loginFlow.loginWithRandomUser();

        IHomePage homePage = HomePageFactory.getHomePage(driver);
        assertTrue(homePage.isDisplayed());
    }

//    @Test(retryAnalyzer = BaseTest.class)
//    public void LoginCurrentUser() throws InterruptedException {
//        ILoginFlow loginFlow = LoginPageFactory.getLoginFlow(driver);
//        loginFlow.loginWithCurrentUser();
//
//        IHomePage homePage = HomePageFactory.getHomePage(driver);
//        assertTrue(homePage.isDisplayed());
//
//    }
//
//    @Test(retryAnalyzer = BaseTest.class)
//    public void LoginInvalidNumber() throws InterruptedException {
//        ILoginFlow loginFlow = LoginPageFactory.getLoginFlow(driver);
//        loginFlow.loginWithInvalidNumber();
//    }
//
//    @Test(retryAnalyzer = BaseTest.class)
//    public void LoginInvalidCode() throws InterruptedException {
//        ILoginFlow loginFlow = LoginPageFactory.getLoginFlow(driver);
//        loginFlow.loginWithInvalidCode("123456");
//    }
//
//    @Test(retryAnalyzer = BaseTest.class)
//    public void LoginInvalidAccountDetails() throws InterruptedException {
//        ILoginFlow loginFlow = LoginPageFactory.getLoginFlow(driver);
//        loginFlow.loginWithInvalidAccountDetails();
//    }
//    @Test(retryAnalyzer = BaseTest.class)
//    public void LoginResendCodeBlock() throws InterruptedException {
//        ILoginFlow loginFlow = LoginPageFactory.getLoginFlow(driver);
//        loginFlow.loginResendCodeBlock();
//    }
}