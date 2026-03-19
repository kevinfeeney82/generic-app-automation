package com.test.passenger.app.driver;

import com.test.passenger.app.data.GlobalVariables;
import com.test.passenger.app.data.TestData;
import com.test.passenger.app.helperClasses.ElementInteractionHelpers;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.WebElement;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.remote.AutomationName;
import org.openqa.selenium.By;
import org.openqa.selenium.html5.Location;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class IcabbiIOSDriver extends IcabbiDriverBase<IOSDriver, WebElement> {
    private final ElementInteractionHelpers elementInteractionHelpers;

    public IcabbiIOSDriver(String language, String country, DriverInitialization initializationCallback) throws MalformedURLException {
        super(language, country, initializationCallback);
        this.elementInteractionHelpers = new ElementInteractionHelpers(driver);
    }

    @Override
    protected IOSDriver createDriver(URL url, String language, String country) {
        return new IOSDriver(url, configureOptions(language, country));
    }

    @Override
    public void pressKey(AndroidKey key) {

    }

    protected XCUITestOptions configureOptions(String language, String country) {
        System.out.println("method(GlobalVariables) :: " + GlobalVariables.getMethodName());
        System.out.println("test :: " + GlobalVariables.getTestName());
        System.out.println("device :: " + GlobalVariables.getDevice());
        System.out.println("version :: " + GlobalVariables.getVersion());
        System.out.println("platform :: " + GlobalVariables.getPlatform());
        System.out.println("date :: " + TestData.todaysDate());

        XCUITestOptions options = new XCUITestOptions();

//        String appUrl = LambdaAPI.uploadApp("src/test/java/com/icabbi/passenger/app/apps/Passenger.ipa", "Passenger");
        options.setApp("src/test/java/com/icabbi/passenger/app/apps/Passenger.ipa");
//        System.out.println("App URL: " + appUrl); // Returns: lt://APP123...

//        System.out.println("apps ::" + LambdaAPI.getApps("ios"));

        String bundleId = "com.icabbi.passengerapp.3";
        options.setBundleId(bundleId);


//        options.setApp(appUrl);
        options.setAutomationName(AutomationName.IOS_XCUI_TEST);
        options.setWdaStartupRetries(6);
        options.setWdaStartupRetryInterval(Duration.ofSeconds(10));
        options.setShowIosLog(false);
        options.setShowXcodeLog(false);
        options.setLanguage(language);
        options.setLocale(country);
        options.setCapability("location", TestData.location());
        options.setPlatformName(GlobalVariables.getPlatform());
        options.setDeviceName(GlobalVariables.getDevice());
        options.setBundleId(bundleId);
        options.setNoReset(true);
        // Set permissions as JSON string
        String permissions = String.format(
                "{\"%s\": {\"location\": \"always\", \"notifications\": \"yes\"}}",
                bundleId
        );
        options.setCapability("permissions", permissions);

//        options.setCapability("region", "EU");
        options.setCapability("autoAcceptAlerts", false);
        options.setCapability("autoGrantPermissions", false); // for auto premission
        options.setCapability("locationServicesEnabled", true);
        options.setCapability("locationServicesAuthorized", true);

        options.setCapability("appiumVersion", "latest");
        options.setCapability("idleTimeout", "600");
//        options.setCapability("isRealMobile", true);
//        options.setCapability("devicelog", true);
//        options.setCapability("visual", true);
//        options.setCapability("network", false);
//        options.setCapability("console", true);
//        options.setCapability("video", true);
//        options.setCapability("tunnel", false);
//        options.setCapability("w3c", true);

//        options.setCapability("build", GlobalVariables.getSuiteName() + "_" + TestData.todaysDate() + "_" + GlobalVariables.getTestTime());
//        options.setCapability("project", GlobalVariables.getProject());

        return options;
    }

//    @Override
//    public Boolean pollTwoElements(By element1, By element2, long time) throws InterruptedException {
//        return elementInteractionHelpers.pollTwoElements(element1, element2, time);
//    }

    public void scrollToElement(String element) {
        elementInteractionHelpers.scrollToElement(element);
    }

    private boolean isElementPresent(By locator) {
        return elementInteractionHelpers.isElementPresent(locator);
    }

    @Override
    public void setLocation(Double latitude, Double longitude) {
        this.driver.setLocation(new Location(latitude, longitude, 0.00));
    }

    @Override
    public void hideKeyboard() {
        driver.hideKeyboard();
    }

//    @Override
//    public void touchAndMove(int startX, int startY, int endX, int endY) {
//        elementInteractionHelpers.touchAndMove(startX, startY, endX, endY);
//    }

//    @Override
//    public void swipeWithPercentages() {
//        elementInteractionHelpers.swipeWithPercentages();
//    }

    @Override
    public By returnElementById(String id) {
        return By.name(id);
    }
//    @Override
//    public WebElement findElementById(String id) {
//        try {
//            return driver.findElement(By.name(id));
//        } catch (Exception e) {
//            this.log("Find Element By Id Error: " + e.getMessage());
//        }
//        return null;
//    }
}