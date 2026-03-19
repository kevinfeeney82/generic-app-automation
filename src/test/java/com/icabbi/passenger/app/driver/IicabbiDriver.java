package com.icabbi.passenger.app.driver;

import io.appium.java_client.android.nativekey.AndroidKey;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public interface IicabbiDriver {
    void log(String message);

    void quit();

    boolean isIOS();

    String currentPageSourceXML();

    void sleep(int milliseconds);

    boolean waitForWebElementClickable(WebElement element, Duration timeLimitInSeconds);

    Boolean waitForWebElementPresenceLocation(By location, Duration timeLimitInSeconds);

    By returnElementByXPath(String id);

    By returnElementById(String id);

    void setLocation(Double latitude, Double longitude);

    void hideKeyboard();
    void pressKey(AndroidKey enter);

    WebElement findElement(By by);
}