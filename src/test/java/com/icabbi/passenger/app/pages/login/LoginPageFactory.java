package com.icabbi.passenger.app.pages.login;

import com.icabbi.passenger.app.driver.IicabbiDriver;

public class LoginPageFactory {

    public static ILoginFlow getLoginFlow(IicabbiDriver driver) {
        if (driver.isIOS()) {
            return new LoginFlowIOS(driver);
        } else {
            return new LoginFlowAndroid(driver);
        }
    }

    public static ILoginPhoneNumberPage getPhoneNumberPage(IicabbiDriver driver) {
        if (driver.isIOS()) {
            return new LoginPhoneNumberPageIOS(driver);
        } else {
            return new LoginPhoneNumberPageAndroid(driver);
        }
    }

    public static ILoginCodePage getLoginCodePage(IicabbiDriver driver) {
        if (driver.isIOS()) {
            return new LoginCodePageIOS(driver);
        } else {
            return new LoginCodePageAndroid(driver);
        }
    }

    public static ILoginPaymentMethodPage getLoginPaymentMethodPage(IicabbiDriver driver) {
        if (driver.isIOS()) {
            return new LoginPaymentMethodPageIOS(driver);
        } else {
            return new LoginPaymentMethodPageAndroid(driver);
        }
    }

    public static ILoginTandCPage getLoginTandCPage(IicabbiDriver driver) {
        if (driver.isIOS()) {
            return new TandCPageIOS(driver);
        } else {
            return new TandCPageAndroid(driver);
        }
    }

    public static ILoginAccountSetupPage getLoginAccountSetupPage(IicabbiDriver driver) {
        if (driver.isIOS()) {
            return new LoginAccountSetupPageIOS(driver);
        } else {
            return new LoginAccountSetupPageAndroid(driver);
        }
    }
}