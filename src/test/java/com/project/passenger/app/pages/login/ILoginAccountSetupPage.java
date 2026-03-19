package com.project.passenger.app.pages.login;

public interface ILoginAccountSetupPage {
    boolean isDisplayed(String phoneNumber);

    boolean isDisplayedAccountSetupErrors();

    void pressContinue();

    void enterFirstName(String code);

    void enterLastName(String code);

    void enterEmail(String lastName);

    void enterInvalidEmail();
}
