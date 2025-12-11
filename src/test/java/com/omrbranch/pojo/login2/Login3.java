package com.omrbranch.pojo.login2;

import com.omrbranch.baseclass.BaseClass;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

/**
 * Tries multiple request shapes to find where the API accepts api_key.
 * - header "api_key"
 * - header "x-api-key"
 * - Authorization: Bearer ...
 * - JSON body {"api_key":"..."}
 * - form param (application/x-www-form-urlencoded)
 *
 * Run this as a normal Java application. It prints request/response for each attempt.
 */
public class Login3 extends BaseClass {

    private static final String PATH = "/api/loginWithApiKey";
    private static final String KEY = "XYZ3366stu24495";

    public void runAllAttempts() {
        try {
            System.out.println("=== Attempt 1: Header 'api_key' ===");
            initRequest();
            addHeader("api_key", KEY);
            addHeader("Content-Type", "application/json"); // harmless
            logRequest();
            Response r1 = sendRequest("POST", PATH);
            logResponse();
            printSummary(r1);
            if (isSuccess(r1)) return;

            System.out.println("\n=== Attempt 2: Header 'x-api-key' ===");
            initRequest();
            addHeader("x-api-key", KEY);
            addHeader("Content-Type", "application/json");
            logRequest();
            Response r2 = sendRequest("POST", PATH);
            logResponse();
            printSummary(r2);
            if (isSuccess(r2)) return;

            System.out.println("\n=== Attempt 3: Authorization Bearer ===");
            initRequest();
            addHeader("Authorization", "Bearer " + KEY);
            addHeader("Content-Type", "application/json");
            logRequest();
            Response r3 = sendRequest("POST", PATH);
            logResponse();
            printSummary(r3);
            if (isSuccess(r3)) return;

            System.out.println("\n=== Attempt 4: JSON body {\"api_key\":\"...\"} ===");
            initRequest();
            addHeader("Content-Type", "application/json");
            addPayload("{\"api_key\":\"" + KEY + "\"}");
            logRequest();
            Response r4 = sendRequest("POST", PATH);
            logResponse();
            printSummary(r4);
            if (isSuccess(r4)) return;

            System.out.println("\n=== Attempt 5: form param (x-www-form-urlencoded) ===");
            initRequest();
            addHeader("Content-Type", "application/x-www-form-urlencoded");
            // use reqSpec directly to set form param (reqSpec is protected in BaseClass)
            ensureRequestInitialized();
            reqSpec.formParam("api_key", KEY);
            logRequest();
            Response r5 = sendRequest("POST", PATH);
            logResponse();
            printSummary(r5);
            if (isSuccess(r5)) return;

            System.out.println("\n=== Attempt 6: Nested JSON guess {data:{api_key:...}} ===");
            initRequest();
            addHeader("Content-Type", "application/json");
            addPayload("{\"data\":{\"api_key\":\"" + KEY + "\"}}");
            logRequest();
            Response r6 = sendRequest("POST", PATH);
            logResponse();
            printSummary(r6);
            if (isSuccess(r6)) return;

            System.out.println("\n=== All attempts finished. None returned success. ===");
        } catch (Exception e) {
            System.err.println("[EXCEPTION] During trials:");
            e.printStackTrace();
        }
    }

    private boolean isSuccess(Response r) {
        if (r == null) return false;
        int sc = r.getStatusCode();
        // treat 2xx as success
        return sc >= 200 && sc < 300;
    }

    private void printSummary(Response r) {
        if (r == null) {
            System.out.println("[SUMMARY] response == null");
            return;
        }
        System.out.println("[SUMMARY] Status: " + r.getStatusCode());
        String body = r.getBody() == null ? null : r.getBody().asPrettyString();
        System.out.println("[SUMMARY] Body:\n" + body);
    }

    public static void main(String[] args) {
        new Login3().runAllAttempts();
    }
}

