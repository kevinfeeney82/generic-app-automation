package com.project.passenger.app.pages.login;

import com.project.passenger.app.api.PassengerAPI;
import com.project.passenger.app.data.RandomPhoneNumber;
import com.project.passenger.app.data.TestData;
import com.project.passenger.app.driver.projectDriver;

import java.util.Random;

import static org.junit.Assert.assertTrue;

public abstract class BaseLoginFlow implements ILoginFlow {
    protected final projectDriver driver;

    public BaseLoginFlow(projectDriver driver) {
        this.driver = driver;
    }

    @Override
    public String loginWithRandomUser() throws InterruptedException {
        String phoneNumber = setupRandomPhoneNumber();

        enterPhoneNumberAndContinue(phoneNumber);
        enterOTP();
        termsAndConditions();
        accountSetup();
        paymentMethods();

        // TODO: Implement popup handling

        return phoneNumber;
    }

    @Override
    public String loginWithCurrentUser() throws InterruptedException {
        String phoneNumber = setupRandomPhoneNumber();

        PassengerAPI.validPassengerRegistration("+1" + phoneNumber, true);
        enterPhoneNumberAndContinue(phoneNumber);
        enterOTPCurrentUser();
        termsAndConditions();
//        paymentMethods();

        // TODO: Implement popup handling

        return phoneNumber;
    }
    @Override
    public String loginWithRandomUserWithCard() throws InterruptedException {
        String phoneNumber = setupRandomPhoneNumber();

        enterPhoneNumberAndContinue(phoneNumber);
        enterOTP();
        termsAndConditions();
        accountSetup();
        paymentMethodsWithCard();

        // TODO: Implement popup handling

        return phoneNumber;
    }

    @Override
    public void loginWithRandomUserToTandCs() throws InterruptedException {
        String phoneNumber = setupRandomPhoneNumber();

        enterPhoneNumberAndContinue(phoneNumber);
        enterOTP();
//        accountSetup();
//        paymentMethods();

    }
    @Override
    public void loginWithInvalidNumber() {
        enterPhoneNumberAndContinue("12345");

        ILoginPhoneNumberPage loginPhoneNumberPage = LoginPageFactory.getPhoneNumberPage(driver);
        assertTrue("Expected 'Enter Valid Number' message to be displayed",
                loginPhoneNumberPage.isDisplayedEnterValidNumber());
    }

    @Override
    public void loginWithInvalidCode(String code) throws InterruptedException {
        String phoneNumber = setupRandomPhoneNumber();

        enterPhoneNumberAndContinue(phoneNumber);
        enterOTP(code);

        ILoginPhoneNumberPage loginPhoneNumberPage = LoginPageFactory.getPhoneNumberPage(driver);
        assertTrue("Expected 'Verification Code Expired' message to be displayed",
                loginPhoneNumberPage.isDisplayedVerificationCodeExpired());
    }
    @Override
    public void loginResendCodeBlock() throws InterruptedException {
        Random random = new Random();
        int lastThreeDigits = random.nextInt(1000); // Generates 0-999
        String phoneNumber = String.format("5005551%03d", lastThreeDigits);
        enterPhoneNumberAndContinue(phoneNumber);

        ILoginCodePage loginCodePage = LoginPageFactory.getLoginCodePage(driver);

        boolean isDisplayed = false;
        int maxAttempts = 5;

        for (int i = 0; i < maxAttempts && !isDisplayed; i++) {
            loginCodePage.clickResendCode();
            isDisplayed = loginCodePage.isDisplayedResendCodeError();
        }

        assertTrue(isDisplayed);
    }

    @Override
    public String loginWithInvalidAccountDetails() throws InterruptedException {
        String phoneNumber = setupRandomPhoneNumber();

        enterPhoneNumberAndContinue(phoneNumber);
        enterOTP();
        termsAndConditions();
        continueNoData();
        continueInvalidEmail();

        // TODO: Implement payment handling
        // TODO: Implement popup handling

        return phoneNumber;
    }

    // Helper Methods

    /**
     * Sets up a random phone number and resets it in the system
     * @return The phone number (without country code)
     * @throws InterruptedException if the reset operation is interrupted
     */
    protected String setupRandomPhoneNumber() throws InterruptedException {
        String phoneNumber = RandomPhoneNumber.randomizePhoneNumber();
        String fullPhoneNumber = "+1" + phoneNumber;

        PassengerAPI.validResetPhoneNumber(fullPhoneNumber);

        return phoneNumber;
    }

    /**
     * Enters phone number and proceeds to next step
     */
    protected void enterPhoneNumberAndContinue(String phoneNumber) {
        ILoginPhoneNumberPage loginPhoneNumberPage = LoginPageFactory.getPhoneNumberPage(driver);

        assertTrue("Login phone number page should be displayed",
                loginPhoneNumberPage.isDisplayed());

        loginPhoneNumberPage.selectCountry();
        loginPhoneNumberPage.enterPhoneNumber(phoneNumber);

        assertTrue("Continue button should be enabled",
                loginPhoneNumberPage.isContinueEnabled());

        loginPhoneNumberPage.pressContinue();
    }

    /**
     * Enters the default OTP code (000000)
     */
    protected void enterOTP() {
        enterOTP("000000");
    }

    protected void enterOTPCurrentUser() {
        enterOTPCurrentUser("000000");
    }

    /**
     * Enters a specific OTP code
     * @param code The OTP code to enter
     */
    protected void enterOTP(String code) {
        ILoginCodePage loginCodePage = LoginPageFactory.getLoginCodePage(driver);

        assertTrue("Login code page should be displayed",
                loginCodePage.isDisplayed());

        loginCodePage.enterCode(code);
    }

    /**
     * Enters a specific OTP code
     * @param code The OTP code to enter
     */
    protected void enterOTPCurrentUser(String code) {
        ILoginCodePage loginCodePage = LoginPageFactory.getLoginCodePage(driver);

        assertTrue("Login code page should be displayed",
                loginCodePage.isDisplayedCurrentUser());

        loginCodePage.enterCode(code);
    }

    /**
     * Completes the account setup with randomly generated data
     */
    protected void accountSetup() {
        ILoginAccountSetupPage loginAccountSetupPage = LoginPageFactory.getLoginAccountSetupPage(driver);

        String name = TestData.generateRandomString(10);
        String firstName = "auto" + name;
        String lastName = "auto" + name;
        String email = generateRandomEmail(name);

        assertTrue("Account setup page should be displayed",
                loginAccountSetupPage.isDisplayed(""));

        loginAccountSetupPage.enterFirstName(firstName);
        loginAccountSetupPage.enterLastName(lastName);
        loginAccountSetupPage.enterEmail(email);
        loginAccountSetupPage.pressContinue();
    }

    /**
     * Generates a random email address
     * @param baseName Base name for the email
     * @return Random email address
     */
    protected String generateRandomEmail(String baseName) {
        String domain = TestData.generateRandomString(8);
        return baseName + "@" + domain + ".com";
    }

    /**
     * set up payment methods
     */
    protected void paymentMethods() {
        ILoginPaymentMethodPage paymentMethodPage = LoginPageFactory.getLoginPaymentMethodPage(driver);

        assertTrue("Payment Methods page should be displayed",
                paymentMethodPage.isDisplayed());

        paymentMethodPage.pressSkipForNow();
    }
    /**
     * set up payment methods with card
     */
    protected void paymentMethodsWithCard() {
        ILoginPaymentMethodPage paymentMethodPage = LoginPageFactory.getLoginPaymentMethodPage(driver);

        assertTrue("Payment Methods page should be displayed",
                paymentMethodPage.isDisplayed());

        paymentMethodPage.addCard();
        assertTrue(paymentMethodPage.isDisplayedTestCard());

        paymentMethodPage.pressContinue();
    }

    /**
     * Accepts terms and conditions
     */
    protected void termsAndConditions() {
        ILoginTandCPage loginTandCPage = LoginPageFactory.getLoginTandCPage(driver);

        assertTrue("Terms and Conditions page should be displayed",
                loginTandCPage.isDisplayed());

        loginTandCPage.pressStayUpToDate();
        loginTandCPage.pressAccept();
    }

    /**
     * Attempts to continue without entering any data
     * Validates that appropriate errors are displayed
     */
    protected void continueNoData() {
        ILoginAccountSetupPage loginAccountSetupPage = LoginPageFactory.getLoginAccountSetupPage(driver);

        loginAccountSetupPage.pressContinue();

        assertTrue("Account setup errors should be displayed when no data is entered",
                loginAccountSetupPage.isDisplayedAccountSetupErrors());
    }

    /**
     * Enters invalid email and validates error message
     */
    protected void continueInvalidEmail() {
        ILoginAccountSetupPage loginAccountSetupPage = LoginPageFactory.getLoginAccountSetupPage(driver);

        loginAccountSetupPage.enterInvalidEmail();

        assertTrue("Account setup errors should be displayed for invalid email",
                loginAccountSetupPage.isDisplayedAccountSetupErrors());
    }
}