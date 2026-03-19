package com.project.passenger.app.api;

import com.project.passenger.app.data.TestData;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matchers;

import java.io.File;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

public class PassengerAPI {

    // Default headers
    private static final String TEST_AGENT_HEADER = "X-Test-Agent";
    private static final String TEST_AGENT_VALUE = "QA-Automation";
    private static final String ACCEPT_HEADER = "Accept";
    private static final String CONTENT_TYPE = "application/json";
    private static final String X_PASSENGER_APP_ID_HEADER = "X-Passenger-App-Id";
    private static final String X_PASSENGER_APP_ID = "papp_01kabr9dkg669sdkbs72g9yw43";

    // Configuration constants
    private static final String PASS_APP_URL = "https://staging.app.icabbi.com/api";
    private static final String USERNAME_TEST_AUTH = "test@icabbi.com";
    private static final String PASSWORD_TEST_AUTH = "test123456";

    private final TestData testData;

    /**
     * Constructor
     *
     * @param testData TestData instance for generating test data
     */
    public PassengerAPI(TestData testData) {
        this.testData = testData;
    }

    /**
     * Create base request with default headers
     */
    private static RequestSpecification baseRequest() {
        return RestAssured
                .given()
                .baseUri(PASS_APP_URL)
                .header(TEST_AGENT_HEADER, TEST_AGENT_VALUE)
                .header(ACCEPT_HEADER, CONTENT_TYPE)
                .header(X_PASSENGER_APP_ID_HEADER, X_PASSENGER_APP_ID)
                .contentType(CONTENT_TYPE);
    }

    /**
     * Create base request for multipart/form-data (file uploads)
     */
    private RequestSpecification baseRequestMultipart() {
        return RestAssured
                .given()
                .baseUri(PASS_APP_URL)
                .header(TEST_AGENT_HEADER, TEST_AGENT_VALUE)
                .header(ACCEPT_HEADER, CONTENT_TYPE);
    }

    /**
     * Valid OTP request
     *
     * @param phoneNumber Phone number to request OTP for
     * @return Response containing verification_id
     */
    public static Response validOtpRequest(String phoneNumber) {
        System.out.println("Phone Number: " + phoneNumber);

        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("phone", phoneNumber);

        return baseRequest()
                .basePath("/otp/request")
                .body(requestBody)
                .when()
                .post()
                .then()
                .statusCode(200)
                .extract()
                .response();
    }

    /**
     * Valid token request
     *
     * @param verificationId Verification ID from OTP request
     * @return Response containing otp_token
     */
    public static Response validTokenRequest(String verificationId) {
        System.out.println("valid-token-request:");
        Map<String, String> validCode = new HashMap<>();
        validCode.put("verification_id", verificationId);
        validCode.put("code", "000000");

        return baseRequest()
                .basePath("/otp/verify")
                .body(validCode)
                .when()
                .post()
                .then()
                .statusCode(200)
                .extract()
                .response();
    }

    /**
     * Register passenger request
     *
     * @param otpToken          OTP token from token request
     * @param verifiedPassenger Whether to auto-verify email
     * @return Response containing passenger details and token
     */
    public static Response validRegisterPassengerRequest(String otpToken, boolean verifiedPassenger) {
        String randomString = TestData.generateRandomString(12);
        String email = randomString + "@email.com";
        System.out.println("email :: " + email);
        System.out.println("otp valid-register-passenger-request: " + otpToken);

        Map<String, String> registrationRequest = new HashMap<>();
        registrationRequest.put("first_name", "firstName");
        registrationRequest.put("last_name", "lastName");
        registrationRequest.put("email", email);
        registrationRequest.put("otp_token", otpToken);

        RequestSpecification request = baseRequest()
                .basePath("/passenger/register")
                .body(registrationRequest);

        // Add X-Passenger-Service header if verifiedPassenger is true
        if (verifiedPassenger) {
            request.header("X-Passenger-Service", "PassengerAutoVerifiedEmailService");
        }

        return request
                .when()
                .post()
                .then()
                .statusCode(201)
                .extract()
                .response();
    }

    /**
     * Valid OTP and token request
     *
     * @param phoneNumber Phone number
     * @return Map containing verification_id and otp_token
     */
    public static Map<String, String> validOtpAndTokenRequest(String phoneNumber) {
        // Request Verification ID
        Response otpResponse = validOtpRequest(phoneNumber);
        String verificationId = otpResponse.jsonPath().getString("verification_id");

        // Request Valid OTP
        Response tokenResponse = validTokenRequest(verificationId);
        String otpToken = tokenResponse.jsonPath().getString("otp_token");
        System.out.println("otp_token: " + otpToken);

        Map<String, String> result = new HashMap<>();
        result.put("verification_id", verificationId);
        result.put("otp_token", otpToken);
        return result;
    }

    /**
     * Valid Passenger Registration (complete flow)
     *
     * @param phoneNumber       Phone number
     * @param verifiedPassenger Whether to auto-verify email
     * @return Response containing passenger details and token
     */
    public static Response validPassengerRegistration(String phoneNumber, boolean verifiedPassenger) {
        // Request Valid OTP and Token
        Map<String, String> otpData = validOtpAndTokenRequest(phoneNumber);
        String otpToken = otpData.get("otp_token");
        System.out.println("otp_token: " + otpToken);

        // Register Passenger
        return validRegisterPassengerRequest(otpToken, verifiedPassenger);
    }

    /**
     * Resend email verification
     *
     * @param token      Bearer token
     * @param reqHeaders Additional request headers
     * @return Response
     */
    public Response validResendEmailVerification(String token, Map<String, String> reqHeaders) {
        RequestSpecification request = baseRequest()
                .basePath("/passenger/email/verify/resend")
                .header("Authorization", "Bearer " + token);

        // Add custom headers
        if (reqHeaders != null) {
            for (Map.Entry<String, String> header : reqHeaders.entrySet()) {
                request.header(header.getKey(), header.getValue());
            }
        }

        return request
                .when()
                .post()
                .then()
                .extract()
                .response();
    }

    /**
     * Valid reset phone number
     *
     * @param phoneNumber Phone number to reset
     * @return Response
     */
    public static Response validResetPhoneNumber(String phoneNumber) throws InterruptedException {
        String credentials = USERNAME_TEST_AUTH + ":" + PASSWORD_TEST_AUTH;
        String encodedCredentials = Base64.getEncoder().encodeToString(credentials.getBytes());
        String authHeader = "Basic " + encodedCredentials;

        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("phone", phoneNumber);

        Response response = baseRequest()
                .basePath("/qa/reset-phone")
                .header("Authorization", authHeader)
                .body(requestBody)
                .when()
                .post()
                .then()
                .extract()
                .response();

        Thread.sleep(750);
        return response;
    }

    /**
     * Valid change phone number
     *
     * @param phoneNumber New phone number
     * @param bearerToken Bearer token
     * @return Response containing verification_id
     */
    public Response validChangePhoneNumber(String phoneNumber, String bearerToken) {
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("phone", phoneNumber);

        return baseRequest()
                .basePath("/passenger/phone/change")
                .header("Authorization", bearerToken)
                .body(requestBody)
                .when()
                .post()
                .then()
                .statusCode(200)
                .body("verification_id", Matchers.notNullValue())
                .extract()
                .response();
    }

    /**
     * Valid photo upload
     *
     * @param file        File path to upload
     * @param contentType Content type (e.g., "image/jpeg")
     * @param bearerToken Bearer token
     * @return Response
     */
    public Response validPhotoUpload(String file, String contentType, String bearerToken) {
        return baseRequestMultipart()
                .basePath("/passenger/photo/upload")
                .header("Authorization", bearerToken)
                .multiPart("photo", new File(file), contentType)
                .when()
                .post()
                .then()
                .statusCode(200)
                .extract()
                .response();
    }

    /**
     * Valid photo upload with File object
     *
     * @param file        File object to upload
     * @param contentType Content type (e.g., "image/jpeg")
     * @param bearerToken Bearer token
     * @return Response
     */
    public Response validPhotoUpload(File file, String contentType, String bearerToken) {
        return baseRequestMultipart()
                .basePath("/passenger/photo/upload")
                .header("Authorization", bearerToken)
                .multiPart("photo", file, contentType)
                .when()
                .post()
                .then()
                .statusCode(200)
                .extract()
                .response();
    }
}