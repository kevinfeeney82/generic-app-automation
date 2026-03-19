package com.project.passenger.app.pages.home;

import com.project.passenger.app.driver.projectDriver;

public class HomePageFactory {

    public static IHomePage getHomePage(projectDriver driver) {
        if (driver.isIOS()) {
            return new HomePageIOS(driver);
        } else {
            return new HomePageAndroid(driver);
        }
    }

}