package com.project.passenger.app.pages.login;

import com.project.passenger.app.driver.projectDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class BasePhoneNumberPage implements ILoginPhoneNumberPage {
    protected final projectDriver driver;

    public BasePhoneNumberPage(projectDriver driver) {
        this.driver = driver;
    }

    private WebElement findPhoneNumberCountryDropdown() {
        return driver.findElement(this.phoneNumberCountryDropdown());
    }
    private By phoneNumberCountryDropdown() {
        return driver.returnElementById("qaId/phoneNumberField/countryCodeSelection");
    }

    private WebElement findCanada() {
        return driver.findElement(this.canada());
    }

    private By canada() {
        return driver.returnElementById("qaId/countryCodeSelection/country_CA/name");
    }

    private WebElement findPhoneNumberElement() {
        return driver.findElement(this.phoneNumberElement());
    }
    private By phoneNumberElement() {
        return driver.returnElementById("qaId/phoneNumberField/phoneInput/field");
    }

    private WebElement findCountryElement() {
        return driver.findElement(this.countryElement());
    }
    private By countryElement() {
        return driver.returnElementById("qaId/countryCodeSelection/searchInput/field");
    }

    private By enterMobileNumber() {
          return driver.returnElementById("qaId/phoneInput/prompt");
    }

    private By enterValidNumber() {
        return driver.returnElementById("qaId/phoneNumberField/phoneInput/supportingText");
    }

    private By verificationCodeExpired() {
        return driver.returnElementById("qaId/phoneOtpInput/input/supportingText");
    }

    private By poweredByiCabbi() {
        return driver.returnElementById("qaId/phoneInput/whiteLabelText");
    }

    private WebElement findContinueButton() {
        return driver.findElement(this.continueButton());
    }

    private By continueButton() {
        return driver.returnElementById("qaId/phoneInput/cta");
    }

    private By inputCountryCode() {
        return driver.returnElementById("qaId/phoneNumberField/countryCodeSelection");
    }

    @Override
    public boolean isDisplayed() {
        return this.driver.waitForWebElementPresenceLocation(enterMobileNumber(), Duration.ofSeconds(40))
                && this.driver.waitForWebElementPresenceLocation(poweredByiCabbi(), Duration.ofSeconds(40))
                && this.driver.waitForWebElementPresenceLocation(phoneNumberElement(), Duration.ofSeconds(40))
                && this.driver.waitForWebElementPresenceLocation(continueButton(), Duration.ofSeconds(20))
                && this.driver.waitForWebElementPresenceLocation(inputCountryCode(), Duration.ofSeconds(20));
    }

    @Override
    public boolean isContinueEnabled() {
        return driver.waitForWebElementClickable(findContinueButton(), Duration.ofSeconds(5));
    }

    @Override
    public boolean isDisplayedEnterValidNumber() {
        return this.driver.waitForWebElementPresenceLocation(enterValidNumber(), Duration.ofSeconds(40));
    }

    @Override
    public boolean isDisplayedVerificationCodeExpired() {
        System.out.println(driver.currentPageSourceXML());
        return this.driver.waitForWebElementPresenceLocation(verificationCodeExpired(), Duration.ofSeconds(40));
    }

    @Override
    public void selectCountry() {
        assertTrue(this.driver.waitForWebElementPresenceLocation(phoneNumberCountryDropdown(), Duration.ofSeconds(20)));
        this.findPhoneNumberCountryDropdown().click();

        assertTrue(this.driver.waitForWebElementPresenceLocation(countryElement(), Duration.ofSeconds(20)));
        this.findCountryElement().clear();
        this.findCountryElement().sendKeys("canada");

        assertTrue(this.driver.waitForWebElementPresenceLocation(canada(), Duration.ofSeconds(20)));
        this.findCanada().click();
    }

    @Override
    public void enterPhoneNumber(String phoneNumber) {
        assertTrue(this.driver.waitForWebElementPresenceLocation(phoneNumberElement(), Duration.ofSeconds(20)));
        this.findPhoneNumberElement().click();
        System.out.println("Enter phone number " + phoneNumber);
        findPhoneNumberElement().clear();
        findPhoneNumberElement().sendKeys(phoneNumber);
        System.out.println("Sent Keys");
    }

    @Override
    public void pressContinue() {
        assertTrue("Continue button not enabled", findContinueButton().isEnabled());
        findContinueButton().click();
    }
}
