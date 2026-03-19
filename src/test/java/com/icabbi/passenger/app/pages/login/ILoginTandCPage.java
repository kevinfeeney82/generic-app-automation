package com.icabbi.passenger.app.pages.login;

public interface ILoginTandCPage {
    boolean isDisplayed();

    boolean isDisplayedTermsAndConditionsPage();

    boolean isDisplayedPrivacyPolicyPage();

    void pressAccept();
    void pressTAndC();
    void pressPrivacyPolicy();

    void pressStayUpToDate();
}
