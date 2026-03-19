package com.icabbi.passenger.app.pages.login;

import com.icabbi.passenger.app.driver.IicabbiDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class LoginPaymentMethodPageIOS extends BasePaymentMethodPage {
    public LoginPaymentMethodPageIOS(IicabbiDriver driver) {
        super(driver);
    }

    private WebElement findSkipButton() {
        return driver.findElement(this.skipButton());
    }
    private WebElement findAddCardButton() {
        return driver.findElement(this.addCardButton());
    }
    private WebElement findContinueButton() {
        return driver.findElement(this.continueButton());
    }

    private By skipButton() {
        return driver.returnElementById( "qaId/paymentSetup/skip");
    }
    private By backButton() {
        return driver.returnElementById( "qaId/backButton");
    }
    private By paymentMethod() {
        return driver.returnElementById( "qaId/title");
    }
    private By preferredPayment() {
        return driver.returnElementById( "qaId/paymentManagement/subtitle");
    }
    private By selectPaymentMethod() {
        return driver.returnElementById( "qaId/paymentManagement/selectPaymentMethod_0");
    }
    private By addCardButton() {
        return driver.returnElementById( "qaId/paymentManagement/addCard/leadingText");
    }
    private By continueButton() {
        return driver.returnElementById( "qaId/paymentManagement/cta/text");
    }
    private By testCard() {
        return driver.returnElementById( "qaId/paymentManagement/selectPaymentMethod_0");
    }

    private By stripeCardNumber() {
        return driver.returnElementById("Card number");
    }
    private By stripeDate() {
        return driver.returnElementById("expiration date");
    }
    private By stripeCVC() {
        return driver.returnElementById("CVC");
    }
    private By stripeZip() {
        return driver.returnElementById("ZIP");
    }
    private By stripeSetUp() {
        return driver.returnElementById("Set up");
    }

    private WebElement findStripeCardNumber() {
        return driver.findElement(this.stripeCardNumber());
    }
    private WebElement findStripeDate() {
        return driver.findElement(this.stripeDate());
    }
    private WebElement findStripeCVC() {
        return driver.findElement(this.stripeCVC());
    }
    private WebElement findStripeZip() {
        return driver.findElement(this.stripeZip());
    }
    private WebElement findStripeSetUp() {
        return driver.findElement(this.stripeSetUp());
    }

    @Override
    public boolean isDisplayed() {
        return driver.waitForWebElementPresenceLocation(skipButton(), Duration.ofSeconds(120))
                && driver.waitForWebElementPresenceLocation(preferredPayment(), Duration.ofSeconds(120))
//                && driver.waitForWebElementPresenceLocation(selectPaymentMethod(), Duration.ofSeconds(120)) // Google pay not always displaying, possibly lambda
                && driver.waitForWebElementPresenceLocation(addCardButton(), Duration.ofSeconds(120))
                && driver.waitForWebElementPresenceLocation(continueButton(), Duration.ofSeconds(120))
                && driver.waitForWebElementPresenceLocation(paymentMethod(), Duration.ofSeconds(120))
                && driver.waitForWebElementPresenceLocation(backButton(), Duration.ofSeconds(120));
    }
    @Override
    public boolean isDisplayedTestCard() {
        return driver.waitForWebElementPresenceLocation(testCard(), Duration.ofSeconds(120));
    }

    @Override
    public void pressSkipForNow() {
        assertTrue(driver.waitForWebElementPresenceLocation(skipButton(), Duration.ofSeconds(20)));
        findSkipButton().click();
    }

    @Override
    public void pressContinue() {
        assertTrue(driver.waitForWebElementPresenceLocation(continueButton(), Duration.ofSeconds(20)));
        findContinueButton().click();
    }

    @Override
    public void addCard() {
        assertTrue(driver.waitForWebElementPresenceLocation(addCardButton(), Duration.ofSeconds(20)));
        findAddCardButton().click();
        assertTrue(driver.waitForWebElementPresenceLocation(stripeCardNumber(), Duration.ofSeconds(120)));

        System.out.println(driver.currentPageSourceXML());

        assertTrue(driver.waitForWebElementPresenceLocation(stripeDate(), Duration.ofSeconds(20)));
        assertTrue(driver.waitForWebElementPresenceLocation(stripeCVC(), Duration.ofSeconds(20)));
        assertTrue(driver.waitForWebElementPresenceLocation(stripeSetUp(), Duration.ofSeconds(20)));

        this.findStripeCardNumber().sendKeys("4242424242424242");
        this.findStripeDate().sendKeys("1230");
        this.findStripeCVC().sendKeys("123");
        this.findStripeSetUp().click();
    }
}