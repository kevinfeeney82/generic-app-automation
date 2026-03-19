package com.project.passenger.app.pages.login;

public interface ILoginPhoneNumberPage {
    boolean isDisplayed();

    boolean isDisplayedEnterValidNumber();

    boolean isDisplayedVerificationCodeExpired();

    boolean isContinueEnabled();

    void selectCountry();

    void enterPhoneNumber(String phoneNumber);

    void pressContinue();
}
