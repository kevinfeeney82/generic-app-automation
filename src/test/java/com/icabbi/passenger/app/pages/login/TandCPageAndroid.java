package com.icabbi.passenger.app.pages.login;

import com.icabbi.passenger.app.driver.IicabbiDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class TandCPageAndroid extends BaseTandCPage {
    public TandCPageAndroid(IicabbiDriver driver) {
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