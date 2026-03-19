package com.icabbi.passenger.app.pages.home;

import com.icabbi.passenger.app.driver.IicabbiDriver;

public class HomePageFactory {

    public static IHomePage getHomePage(IicabbiDriver driver) {
        if (driver.isIOS()) {
            return new HomePageIOS(driver);
        } else {
            return new HomePageAndroid(driver);
        }
    }

}