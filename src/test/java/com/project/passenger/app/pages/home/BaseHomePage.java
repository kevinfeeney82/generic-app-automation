package com.project.passenger.app.pages.home;

import com.project.passenger.app.driver.projectDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

import static org.junit.Assert.fail;

public class BaseHomePage implements IHomePage{
    protected final projectDriver driver;

    public BaseHomePage(projectDriver driver) {
        this.driver = driver;
    }

    private By whereTo() {
        return driver.returnElementById("qaId/destinationSheet/pickDestination/text");
    }
    private By later() {
        return driver.returnElementById("qaId/destinationSheet/bookLater/text");
    }

    private By homeFavourite() {
        return driver.returnElementById("qaId/destinationSheet/suggestedLocation_0/name");
    }
    private By workFavourite() {
        return driver.returnElementById("qaId/destinationSheet/suggestedLocation_1/name");
    }

    private By home() {
        return driver.returnElementById("qaId/bottomNavigationBar/home");
    }

    private By trips() {
        return driver.returnElementById("qaId/bottomNavigationBar/trips");
    }

    private By account() {
        return driver.returnElementById("qaId/bottomNavigationBar/account");
    }
    private WebElement findAccount() {
        return driver.findElement(this.account());
    }
    private WebElement findWhereTo() {
        return driver.findElement(this.whereTo());
    }



    private By allowOnce() {
        return driver.returnElementByXPath("//*[@name=\"Allow Once\"]");
    }
    private WebElement findAllowOnce() {
        return driver.findElement(this.allowOnce());
    }

    @Override
    public boolean isDisplayed() {
//        driver.sleep(10000);// maybe for ios
//        if(driver.waitForWebElementPresenceLocation(allowOnce(), Duration.ofSeconds(10))){
//            System.out.println("ALLOW!");
//            this.clickAllowOnce();
//        }else{
//            System.out.println("NO ALLOW!");
//            System.out.println(driver.currentPageSourceXML());
//            fail();
//        }


        return  driver.waitForWebElementPresenceLocation(whereTo(), Duration.ofSeconds(60))
                && driver.waitForWebElementPresenceLocation(later(), Duration.ofSeconds(60))
                && driver.waitForWebElementPresenceLocation(homeFavourite(), Duration.ofSeconds(60))
                && driver.waitForWebElementPresenceLocation(workFavourite(), Duration.ofSeconds(60))
/*                && driver.waitForWebElementPresenceLocation(home(), Duration.ofSeconds(60))
                && driver.waitForWebElementPresenceLocation(trips(), Duration.ofSeconds(60))
                && driver.waitForWebElementPresenceLocation(account(), Duration.ofSeconds(60))*/;
    }

    @Override
    public void clickAccount(){
        this.findAccount().click();
    }

    @Override
    public void clickWhereTo(){
        this.findWhereTo().click();
    }


    private void clickAllowOnce(){
        this.findAllowOnce().click();
    }
}
