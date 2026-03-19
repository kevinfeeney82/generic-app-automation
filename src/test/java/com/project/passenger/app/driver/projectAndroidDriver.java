package com.project.passenger.app.driver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import com.project.passenger.app.data.TestData;
import com.project.passenger.app.helperClasses.ElementInteractionHelpers;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.geolocation.AndroidGeoLocation;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.*;
import io.appium.java_client.remote.MobilePlatform;

public class projectAndroidDriver extends projectDriverBase<AndroidDriver, WebElement> {
    private final ElementInteractionHelpers elementInteractionHelpers;

    public projectAndroidDriver(String language, String country, DriverInitialization initializationCallback) throws MalformedURLException {
        super(language, country, initializationCallback);
        this.elementInteractionHelpers = new ElementInteractionHelpers(driver);
    }

    @Override
    protected AndroidDriver createDriver(URL url, String language, String country) {
        return new AndroidDriver(url, configureOptions(language, country));
    }

    protected UiAutomator2Options configureOptions(String language, String country) {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setApp("/Users/kevinfeeney/IdeaProjects/generic_app_automation/src/test/java/com/project/passenger/app/apps/composeApp-production-debug.apk");
        options.setAppPackage("com.icabbi.passengerapp");
        options.setAppActivity("com.icabbi.passengerapp.MainActivity");


        options.setPlatformName(MobilePlatform.ANDROID);
        options.setUiautomator2ServerInstallTimeout(Duration.ofMinutes(5));
        options.setUiautomator2ServerLaunchTimeout(Duration.ofMinutes(5));
        options.setAndroidInstallTimeout(Duration.ofMinutes(4));
        options.setAdbExecTimeout(Duration.ofMinutes(5));
        options.setNewCommandTimeout(Duration.ofMinutes(3));
        options.setAutoGrantPermissions(true);
        options.setGpsEnabled(true);
        options.setLanguage(language);
        options.setLocale(country);
        options.setCapability("location", TestData.location());

        options.setCapability("appiumVersion", "2.2.1");

        options.setCapability("appium:fullReset", true);

        return options;
    }

    @Override
    public void setLocation(Double latitude, Double longitude) {
        this.driver.setLocation(new AndroidGeoLocation(latitude, longitude));
    }

    @Override
    public void hideKeyboard() {
        driver.hideKeyboard();
    }

    @Override
    public void pressKey(AndroidKey key) {
        System.out.println("KEY :: "+key.name());
        driver.pressKey(new KeyEvent(key));
    }


    @Override
    public By returnElementById(String id) {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().resourceId(\"" + id + "\")");
    }
}