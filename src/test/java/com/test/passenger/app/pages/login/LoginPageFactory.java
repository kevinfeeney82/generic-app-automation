package com.test.passenger.app.pages.login;

import com.test.passenger.app.driver.driver;

public class LoginPageFactory {

    public static ILoginFlow getLoginFlow(driver driver) {
        if (driver.isIOS()) {
            return new LoginFlowIOS(driver);
        } else {
            return new LoginFlowAndroid(driver);
        }
    }

    public static ILoginPhoneNumberPage getPhoneNumberPage(driver driver) {
        if (driver.isIOS()) {
            return new LoginPhoneNumberPageIOS(driver);
        } else {
            return new LoginPhoneNumberPageAndroid(driver);
        }
    }

    public static ILoginCodePage getLoginCodePage(driver driver) {
        if (driver.isIOS()) {
            return new LoginCodePageIOS(driver);
        } else {
            return new LoginCodePageAndroid(driver);
        }
    }

    public static ILoginPaymentMethodPage getLoginPaymentMethodPage(driver driver) {
        if (driver.isIOS()) {
            return new LoginPaymentMethodPageIOS(driver);
        } else {
            return new LoginPaymentMethodPageAndroid(driver);
        }
    }

    public static ILoginTandCPage getLoginTandCPage(driver driver) {
        if (driver.isIOS()) {
            return new TandCPageIOS(driver);
        } else {
            return new TandCPageAndroid(driver);
        }
    }

    public static ILoginAccountSetupPage getLoginAccountSetupPage(driver driver) {
        if (driver.isIOS()) {
            return new LoginAccountSetupPageIOS(driver);
        } else {
            return new LoginAccountSetupPageAndroid(driver);
        }
    }
}