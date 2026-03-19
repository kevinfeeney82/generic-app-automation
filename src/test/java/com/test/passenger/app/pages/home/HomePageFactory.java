package com.test.passenger.app.pages.home;

import com.test.passenger.app.driver.driver;

public class HomePageFactory {

    public static IHomePage getHomePage(driver driver) {
        if (driver.isIOS()) {
            return new HomePageIOS(driver);
        } else {
            return new HomePageAndroid(driver);
        }
    }

}