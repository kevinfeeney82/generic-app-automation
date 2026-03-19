package com.project.passenger.app.pages.login;

public interface ILoginFlow {
    String loginWithRandomUser() throws InterruptedException;

    String loginWithRandomUserWithCard() throws InterruptedException;

    String loginWithCurrentUser() throws InterruptedException;

    void loginWithInvalidNumber();

    void loginResendCodeBlock() throws InterruptedException;

    String loginWithInvalidAccountDetails() throws InterruptedException;

    void loginWithInvalidCode(String code) throws InterruptedException;
    void loginWithRandomUserToTandCs() throws InterruptedException;
}
