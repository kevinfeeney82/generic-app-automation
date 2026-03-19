package com.project.passenger.app.api;

import org.apache.commons.codec.binary.Base64;
import org.apache.http.*;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
//import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicHeader;
import org.apache.http.util.EntityUtils;

import static org.junit.Assert.fail;

public class APICall {
    public static String get(String baseURL, String appKey, String secretKey, String endpoint) {
        String apiUrl = baseURL + endpoint;
        String authKey = generateAuthKey(appKey, secretKey);

        System.out.println("apiUrl :: " + apiUrl);
        System.out.println("apiUrl :: " + apiUrl);
        System.out.println("authKey :: " + authKey);

        HttpClient httpClient = HttpClients.createDefault();
        HttpGet httpGet = new HttpGet(apiUrl);

        // Set the Authorization header
        Header authorizationHeader = new BasicHeader("Authorization", authKey);
        httpGet.setHeader(authorizationHeader);

        try {
            HttpResponse response = httpClient.execute(httpGet);
            HttpEntity entity = response.getEntity();
            String responseString = EntityUtils.toString(entity);
            System.out.println("apiUrl :: " + apiUrl);
            System.out.println("responseString :: " + responseString);
            return responseString;
        } catch (Exception e) {
            fail("Call to api URL failed :: " + apiUrl);
            return null;
        }
    }

    public static String postWithBody(String baseURL, String appKey, String secretKey, String endpoint, String requestBody) {
        String apiUrl = baseURL + endpoint;
        String authKey = generateAuthKey(appKey, secretKey);

        System.out.println("apiUrl :: " + apiUrl);
        System.out.println("requestBody :: " + requestBody);
        System.out.println("appKey :: " + appKey);
        System.out.println("secretKey :: " + secretKey);
        System.out.println("authKey :: " + authKey);

        HttpClient httpClient = HttpClients.createDefault();
        HttpPost httpPost = new HttpPost(apiUrl);
        httpPost.setHeader(HttpHeaders.AUTHORIZATION, authKey);
        httpPost.setHeader(HttpHeaders.CONTENT_TYPE, "application/json");

        try {
            StringEntity requestEntity = new StringEntity(requestBody);
            httpPost.setEntity(requestEntity);

            HttpResponse response = httpClient.execute(httpPost);
            HttpEntity entity = response.getEntity();
            String responseString = EntityUtils.toString(entity);
            System.out.println("responseString :: " + responseString);
            return responseString;
        } catch (Exception e) {
            fail("Call to api URL failed :: " + apiUrl);
            return null;
        }
    }

    public static String postWithBodyNoAuth(String baseURL, String endpoint, String requestBody) {
        String apiUrl = baseURL + endpoint;

        System.out.println("apiUrl :: " + apiUrl);
        System.out.println("requestBody :: " + requestBody);

        HttpClient httpClient = HttpClients.createDefault();
        HttpPost httpPost = new HttpPost(apiUrl);
        httpPost.setHeader(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded");

        try {
            StringEntity requestEntity = new StringEntity(requestBody);
            httpPost.setEntity(requestEntity);

            HttpResponse response = httpClient.execute(httpPost);
            HttpEntity entity = response.getEntity();
            String responseString = EntityUtils.toString(entity);
            System.out.println("responseString :: " + responseString);
            return responseString;
        } catch (Exception e) {
            fail("Call to api URL failed :: " + apiUrl);
            return null;
        }
    }

    private static String generateAuthKey(String appKey, String secretKey) {
        String credentials = appKey + ":" + secretKey;
        byte[] credentialsBytes = credentials.getBytes();
        String encodedCredentials = Base64.encodeBase64String(credentialsBytes);
        return "Basic " + encodedCredentials;
    }
}
