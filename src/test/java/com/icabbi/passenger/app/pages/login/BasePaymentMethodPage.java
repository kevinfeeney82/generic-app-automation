package com.icabbi.passenger.app.pages.login;

import com.icabbi.passenger.app.driver.IicabbiDriver;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Arrays;

import static org.junit.Assert.assertTrue;

public class BasePaymentMethodPage implements ILoginPaymentMethodPage {
    protected final IicabbiDriver driver;

    public BasePaymentMethodPage(IicabbiDriver driver) {
        this.driver = driver;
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
        return driver.returnElementById( "qaId/paymentManagement/skip");
    }
    private By backButton() {
        return driver.returnElementById( "qaId/backButton");
    }
    private By paymentMethod() {
        return driver.returnElementById( "qaId/title");
    }
    private By preferredPayment() {
        return driver.returnElementByXPath( "//*[@text=\"Add your preferred payment method\"]");
    }
    private By selectPaymentMethod() {
        return driver.returnElementById( "qaId/paymentManagement/selectPaymentMethod_0");
    }
    private By addCardButton() {
        return driver.returnElementById( "qaId/paymentManagement/addCard");
    }
    private By continueButton() {
        return driver.returnElementById( "qaId/paymentManagement/submit");
    }


    private By testCard() {
        return driver.returnElementById( "qaId/paymentManagement/selectPaymentMethod_0");
    }

    private By stripeCardNumber() {
        return driver.returnElementByXPath("//*[@class=\"android.view.View\" and ./parent::*[@class=\"android.view.View\" and ./following-sibling::*[@text=\"Billing address\"]]]/*[1]");
    }
    private By stripeDate() {
        return driver.returnElementByXPath("(//android.widget.EditText)[2]");
    }
    private By stripeCVC() {
        return driver.returnElementByXPath("//*[@class=\"android.view.View\" and ./parent::*[@class=\"android.view.View\" and ./following-sibling::*[@text=\"Billing address\"]]]/*[5]");
    }
    private By stripeZip() {
        return driver.returnElementByXPath("//*[@class=\"android.view.View\" and ./parent::*[@class=\"android.view.View\" and ./preceding-sibling::*[@text=\"Billing address\"]]]/*[@class=\"android.widget.EditText\"]");
    }
    private By stripeSetUp() {
        return driver.returnElementByXPath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View[2]/android.view.View/android.widget.ScrollView/android.view.View/android.view.View/android.view.View[2]");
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
        assertTrue(driver.waitForWebElementPresenceLocation(stripeZip(), Duration.ofSeconds(20)));
        assertTrue(driver.waitForWebElementPresenceLocation(stripeSetUp(), Duration.ofSeconds(20)));

        this.findStripeCardNumber().sendKeys("4242424242424242");
        this.findStripeDate().sendKeys("1230");
        this.findStripeCVC().sendKeys("123");
        this.findStripeZip().sendKeys("SW1A 0AA");

        driver.hideKeyboard();

        for (int i = 0; i < 6; i++) { //tab 6 times to get to Set Up button
            driver.pressKey(AndroidKey.TAB);
        }

        driver.pressKey(AndroidKey.ENTER); // Click enter on Set Up button
    }
}
