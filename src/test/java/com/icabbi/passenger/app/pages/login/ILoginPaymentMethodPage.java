package com.icabbi.passenger.app.pages.login;

public interface ILoginPaymentMethodPage {
    boolean isDisplayed();
    boolean isDisplayedTestCard();

    void pressSkipForNow();
    void pressContinue();

    void addCard();
}
