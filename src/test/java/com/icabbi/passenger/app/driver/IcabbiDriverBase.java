package com.icabbi.passenger.app.driver;

import com.icabbi.passenger.app.data.LambdaData;
import io.appium.java_client.AppiumDriver;
//import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.*;

import static java.time.Duration.ofMillis;

public abstract class IcabbiDriverBase<D extends AppiumDriver, E extends WebElement> implements IicabbiDriver {
    protected D driver;
    static final String IOS_DRIVER = "com.icabbi.passenger.app.driver.IcabbiIOSDriver";

    private static final String LOCAL_APPIUM_URL = "http://127.0.0.1:4723";

    public IcabbiDriverBase(String language, String country, DriverInitialization initializationCallback) throws MalformedURLException {
        String hub = "https://" + LambdaData.userName + ":" + LambdaData.accessKey + LambdaData.gridURL;

        System.out.println("IcabbiDriverBase pre initializationCallback");
        if (initializationCallback != null) {
            System.out.println("IcabbiDriverBase pre onBeforeInitialization");
            initializationCallback.onBeforeInitialization(this);
        }

        System.out.println("IcabbiDriverBase pre create driver — connecting to " + LOCAL_APPIUM_URL);
        this.driver = createDriver(new URL(LOCAL_APPIUM_URL), language, country);
        System.out.println("after create driver this.driver.getClass :: " + this.driver.getClass());
    }

    protected abstract D createDriver(URL url, String language, String country);

    @Override
    public boolean isIOS() {
        String driverClassName = this.getClass().getName();
        return driverClassName.equals(IOS_DRIVER);
    }

    @Override
    public void quit() {
        System.out.println("DRIVER QUIT");
        this.driver.quit();
    }

    @Override
    public String currentPageSourceXML() {
        try {
            return this.driver.getPageSource();
        } catch (Exception e) {
            return "error";
        }
    }

    public void sleep(int milliseconds) {
        try {
            System.out.println("Sleeping for :: " + milliseconds + " milliseconde");
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    public Boolean waitForWebElementPresenceLocation(By location, Duration timeLimitInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, timeLimitInSeconds);
            wait.until(ExpectedConditions.visibilityOfElementLocated(location));
            return driver.findElement(location).isDisplayed();
        } catch (org.openqa.selenium.NoSuchElementException e) {
            System.out.println("Element not found :: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("Exception occurred :: " + e.getMessage());

            return false;
        }
    }

    @Override
    public boolean waitForWebElementClickable(WebElement element, Duration timeLimitInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, timeLimitInSeconds);
            wait.until(ExpectedConditions.elementToBeClickable(element));
            return element.isEnabled();
        } catch (Exception e) {
            this.log(e.getMessage());
            return false;
        }
    }

    public abstract void pressKey(AndroidKey key);


    @Override
    public void setTestResultLambda(int result) {
        System.out.println("[local] setTestResultLambda skipped, result=" + result);
    }

    @Override
    public void log(String message) {
        System.out.println(message);
    }


    @Override
    public By returnElementByXPath(String xPath) {
        return By.xpath(xPath);
    }


    @Override
    public WebElement findElement(By by) {
        try {
            return driver.findElement(by);
        } catch (Exception e) {
            this.log("Find Element By Id Error: " + e.getMessage());
        }
        return null;
    }


}