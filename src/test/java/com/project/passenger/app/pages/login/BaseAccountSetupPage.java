package com.project.passenger.app.pages.login;

import com.project.passenger.app.driver.projectDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class BaseAccountSetupPage implements ILoginAccountSetupPage {
    protected final projectDriver driver;

    public BaseAccountSetupPage(projectDriver driver) {
        this.driver = driver;
    }

    private By backButton() {
        return driver.returnElementById("qaId/backButton");
    }

    private By accountSetup() {
        return driver.returnElementById("qaId/title");
    }

    private By enterDetails() {
        return driver.returnElementById("qaId/profileInput/subtitle");
    }

    private By firstNameElement() {
        return driver.returnElementById("qaId/profileInput/firstNameInput/field");
    }

    private By lastNameElement() {
        return driver.returnElementById("qaId/profileInput/lastNameInput/field");
    }

    private By phoneNumberElement() {
        return driver.returnElementById("qaId/profileInput/phoneInput/field");
    }

    private By emailElement() {
        return driver.returnElementById("qaId/profileInput/emailInput/field");
    }


    private WebElement findContinueButton() {
        return driver.findElement(this.continueButton());
    }

    private By continueButton() {
        return driver.returnElementById("qaId/profileInput/cta");
    }

    private By enterFirstName() {
        return driver.returnElementById("qaId/profileInput/firstNameInput/supportingText");
    }

    private By enterLastName() {
        return driver.returnElementById("qaId/profileInput/lastNameInput/supportingText");
    }

    private By enterEmailAddress() {
        return driver.returnElementById("qaId/profileInput/emailInput/supportingText");
    }

    private By invalidEmailFormat() {
        return driver.returnElementById("qaId/profileInput/emailInput/supportingText");
    }


    private WebElement findFirstNameElement() {
        return driver.findElement(this.firstNameElement());
    }

    private WebElement findLastNameElement() {
        return driver.findElement(this.lastNameElement());
    }

    private WebElement findEmailElement() {
        return driver.findElement(this.emailElement());

    }

    @Override
    public boolean isDisplayed(String phoneNumber) {
        return driver.waitForWebElementPresenceLocation(backButton(), Duration.ofSeconds(120))
                && driver.waitForWebElementPresenceLocation(accountSetup(), Duration.ofSeconds(20))
                && driver.waitForWebElementPresenceLocation(enterDetails(), Duration.ofSeconds(20))
                && driver.waitForWebElementPresenceLocation(firstNameElement(), Duration.ofSeconds(1))
                && driver.waitForWebElementPresenceLocation(lastNameElement(), Duration.ofSeconds(1))
                && driver.waitForWebElementPresenceLocation(phoneNumberElement(), Duration.ofSeconds(1))
                && driver.waitForWebElementPresenceLocation(continueButton(), Duration.ofSeconds(1));
    }

    @Override
    public boolean isDisplayedAccountSetupErrors() {
        System.out.println(driver.currentPageSourceXML());
        return driver.waitForWebElementPresenceLocation(enterFirstName(), Duration.ofSeconds(60))
                && driver.waitForWebElementPresenceLocation(enterLastName(), Duration.ofSeconds(20))
                && driver.waitForWebElementPresenceLocation(enterEmailAddress(), Duration.ofSeconds(20));
    }

    @Override
    public void pressContinue() {
        assertTrue(driver.waitForWebElementPresenceLocation(continueButton(), Duration.ofSeconds(20)));
        assertTrue(driver.waitForWebElementClickable(findContinueButton(), Duration.ofSeconds(1)));
        findContinueButton().click();
    }

    @Override
    public void enterFirstName(String firstName) {
        findFirstNameElement().sendKeys(firstName);
    }

    @Override
    public void enterLastName(String lastName) {
        findLastNameElement().sendKeys(lastName);
    }

    @Override
    public void enterEmail(String email) {
        findEmailElement().sendKeys(email);
    }

    @Override
    public void enterInvalidEmail() {
        findEmailElement().sendKeys("email");
    }
}
