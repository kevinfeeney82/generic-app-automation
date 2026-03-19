package com.project.passenger.app.pages.login;

import com.project.passenger.app.driver.projectDriver;

public class LoginPageFactory {

    public static ILoginFlow getLoginFlow(projectDriver driver) {
        if (driver.isIOS()) {
            return new LoginFlowIOS(driver);
        } else {
            return new LoginFlowAndroid(driver);
        }
    }

    public static ILoginPhoneNumberPage getPhoneNumberPage(projectDriver driver) {
        if (driver.isIOS()) {
            return new LoginPhoneNumberPageIOS(driver);
        } else {
            return new LoginPhoneNumberPageAndroid(driver);
        }
    }

    public static ILoginCodePage getLoginCodePage(projectDriver driver) {
        if (driver.isIOS()) {
            return new LoginCodePageIOS(driver);
        } else {
            return new LoginCodePageAndroid(driver);
        }
    }

    public static ILoginPaymentMethodPage getLoginPaymentMethodPage(projectDriver driver) {
        if (driver.isIOS()) {
            return new LoginPaymentMethodPageIOS(driver);
        } else {
            return new LoginPaymentMethodPageAndroid(driver);
        }
    }

    public static ILoginTandCPage getLoginTandCPage(projectDriver driver) {
        if (driver.isIOS()) {
            return new TandCPageIOS(driver);
        } else {
            return new TandCPageAndroid(driver);
        }
    }

    public static ILoginAccountSetupPage getLoginAccountSetupPage(projectDriver driver) {
        if (driver.isIOS()) {
            return new LoginAccountSetupPageIOS(driver);
        } else {
            return new LoginAccountSetupPageAndroid(driver);
        }
    }
}