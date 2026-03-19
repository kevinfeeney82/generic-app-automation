package com.project.passenger.app.pages.login;

import com.project.passenger.app.driver.projectDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public abstract class BaseTandCPage implements ILoginTandCPage {
    protected final projectDriver driver;

    public BaseTandCPage(projectDriver driver) {
        this.driver = driver;
    }

    private WebElement findAcceptButton() {
        return driver.findElement(this.acceptButton());
    }

    private By acceptButton() {
        return driver.returnElementById("qaId/legalAcknowledgement/cta");
    }
    private By backButton() {
        return driver.returnElementById("qaId/backButton");
    }
    private By termsAndConditions() {
        return driver.returnElementById("qaId/title");
    }
    private By legalAsk() {
        return driver.returnElementById("qaId/legalAcknowledgement/legalAsk");
    }
    private By marketingOptInCheckbox() {
        return driver.returnElementById("qaId/legalAcknowledgement/marketingOptInCheckbox");
    }
    private By marketingOptInPrompt() {
        return driver.returnElementById("qaId/legalAcknowledgement/marketingOptInPrompt");
    }
    private By stayUpToDateCheckbox() {
        return driver.returnElementById("qaId/legalAcknowledgement/marketingOptInCheckbox");
    }
    private WebElement findStayUpToDateCheckbox() {
        return driver.findElement(this.stayUpToDateCheckbox());
    }
    private By termsAndConditionsLink() {
        return driver.returnElementById("qaId/legalAcknowledgement/termsAndConditions");
    }
    private WebElement findTermsAndConditionsLink() {
        return driver.findElement(this.termsAndConditionsLink());
    }
    private By privacyPolicyLink() {
        return driver.returnElementById("qaId/legalAcknowledgement/privacyPolicy");
 }
    private By termsAndConditionsPage() {
        return driver.returnElementByXPath("//*[@type=\"XCUIElementTypeOther\" and ./parent::*[@type=\"XCUIElementTypeScrollView\"]]/*[@type=\"XCUIElementTypeOther\"]/*[2]");
    }
    private By privacyPolicyPage() {
        return driver.returnElementByXPath("//*[@name=\"Privacy Policy - iCabbi\"]");
    }
    private WebElement findPrivacyPolicyLink() {
        return driver.findElement(this.privacyPolicyLink());
    }

    @Override
    public boolean isDisplayed() {
        return driver.waitForWebElementPresenceLocation(acceptButton(), Duration.ofSeconds(20))
                && driver.waitForWebElementPresenceLocation(backButton(), Duration.ofSeconds(20))
                && driver.waitForWebElementPresenceLocation(termsAndConditions(), Duration.ofSeconds(20))
                && driver.waitForWebElementPresenceLocation(legalAsk(), Duration.ofSeconds(20))
                && driver.waitForWebElementPresenceLocation(marketingOptInCheckbox(), Duration.ofSeconds(20))
                && driver.waitForWebElementPresenceLocation(marketingOptInPrompt(), Duration.ofSeconds(20));
    }
    @Override
    public void pressAccept() {
        assertTrue(driver.waitForWebElementPresenceLocation(acceptButton(), Duration.ofSeconds(30)));
        findAcceptButton().click();
    }
    @Override
    public void pressTAndC(){
        assertTrue(driver.waitForWebElementPresenceLocation(termsAndConditionsLink(), Duration.ofSeconds(30)));
        findTermsAndConditionsLink().click();
    }
    @Override
    public void pressPrivacyPolicy(){
        assertTrue(driver.waitForWebElementPresenceLocation(privacyPolicyLink(), Duration.ofSeconds(30)));
        findPrivacyPolicyLink().click();
    }
    @Override
    public boolean isDisplayedTermsAndConditionsPage() {
        return driver.waitForWebElementPresenceLocation(termsAndConditionsPage(), Duration.ofSeconds(20));
    }
    @Override
    public boolean isDisplayedPrivacyPolicyPage() {
        return driver.waitForWebElementPresenceLocation(privacyPolicyPage(), Duration.ofSeconds(20));
    }
    @Override
    public abstract void pressStayUpToDate();
}
