package com.project.passenger.app.driver;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;

public interface DriverInitialization {
    <D extends AppiumDriver, E extends WebElement> void onBeforeInitialization(projectDriverBase<D, E> driver);
}
