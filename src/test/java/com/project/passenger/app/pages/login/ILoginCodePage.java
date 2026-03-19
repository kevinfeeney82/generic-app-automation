package com.project.passenger.app.pages.login;

public interface ILoginCodePage {
    boolean isDisplayed();

    boolean isDisplayedCurrentUser();

    boolean isDisplayedResendCodeError();

    void enterCode(String code);

    void clickResendCode();
}
