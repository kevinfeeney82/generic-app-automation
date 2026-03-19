package com.test.passenger.app.pages.login;

import com.test.passenger.app.driver.driver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class TandCPageAndroid extends BaseTandCPage {
    public TandCPageAndroid(driver driver) {
        super(driver);
    }

    private By stayUpToDateCheckbox() {
        return driver.returnElementById("qaId/legalAcknowledgement/marketingOptInCheckbox");
    }
    private WebElement findStayUpToDateCheckbox() {
        return driver.findElement(this.stayUpToDateCheckbox());
    }
    @Override
    public void pressStayUpToDate(){
        assertTrue(driver.waitForWebElementPresenceLocation(stayUpToDateCheckbox(), Duration.ofSeconds(30)));
        findStayUpToDateCheckbox().click();
        assertEquals("true", findStayUpToDateCheckbox().getAttribute("checked"));
    }
}