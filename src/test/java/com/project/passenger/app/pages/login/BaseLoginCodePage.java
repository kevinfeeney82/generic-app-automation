package com.project.passenger.app.pages.login;

import com.project.passenger.app.driver.projectDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class BaseLoginCodePage implements ILoginCodePage {
    protected final projectDriver driver;

    public BaseLoginCodePage(projectDriver driver) {
        this.driver = driver;
    }

    private WebElement findOTPCodeField() {
        return driver.findElement(this.OTPCodeField());
    }

    private By OTPCodeField() {
        return driver.returnElementById("qaId/phoneOtpInput/input/field");
    }
    private By enterCodeText() {
        return driver.returnElementById("qaId/title");
    }

    private By codeSent() {
        return driver.returnElementById("qaId/phoneOtpInput/subtitle");
    }

    private By resendCode() {
        return driver.returnElementById("qaId/phoneOtpInput/resendOtp/action");
    }
    private By resedCodeError() {
        return driver.returnElementById("qaId/phoneOtpInput/input/supportingText");
    }
    private WebElement findResendCode() {
        return driver.findElement(this.resendCode());
    }

    private By moreOptions() {
        return driver.returnElementById("qaId/phoneOtpInput/moreOptions");
    }

    private By back() {
        return driver.returnElementById("qaId/backButton");
    }

    @Override
    public boolean isDisplayed() {
        return driver.waitForWebElementPresenceLocation(OTPCodeField(), Duration.ofSeconds(120))
            && driver.waitForWebElementPresenceLocation(enterCodeText(), Duration.ofSeconds(40))
            && driver.waitForWebElementPresenceLocation(codeSent(), Duration.ofSeconds(40))
            && driver.waitForWebElementPresenceLocation(resendCode(), Duration.ofSeconds(40))
            && driver.waitForWebElementPresenceLocation(back(), Duration.ofSeconds(40)); // need to account for languages
    }
    @Override
    public boolean isDisplayedCurrentUser() {
        return driver.waitForWebElementPresenceLocation(OTPCodeField(), Duration.ofSeconds(120))
                && driver.waitForWebElementPresenceLocation(enterCodeText(), Duration.ofSeconds(40))
                && driver.waitForWebElementPresenceLocation(codeSent(), Duration.ofSeconds(40))
//                && driver.waitForWebElementPresenceLocation(moreOptions(), Duration.ofSeconds(40))
                && driver.waitForWebElementPresenceLocation(back(), Duration.ofSeconds(40)); // need to account for languages
    }
    @Override
    public boolean isDisplayedResendCodeError() {
        return driver.waitForWebElementPresenceLocation(resedCodeError(), Duration.ofSeconds(5));
    }

    @Override
    public void enterCode(String code) {
        assertTrue(driver.waitForWebElementPresenceLocation(OTPCodeField(), Duration.ofSeconds(5)));
        findOTPCodeField().click();
        findOTPCodeField().clear();
        findOTPCodeField().sendKeys(code);
    }

    @Override
    public void clickResendCode() {
        assertTrue(driver.waitForWebElementPresenceLocation(resendCode(), Duration.ofSeconds(120)));
        findResendCode().click();
    }
}
