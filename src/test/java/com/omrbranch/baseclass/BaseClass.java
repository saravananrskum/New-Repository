package com.omrbranch.baseclass;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

import io.restassured.RestAssured;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * =============================================================== Project : OMR
 * Branch API Automation Framework Purpose : BaseClass provides reusable
 * Rest-Assured utilities for initializing requests, adding headers, sending
 * HTTP calls, logging, and handling responses.
 *
 * Description : - Loads Config.properties only once (static block) -
 * Initializes Rest-Assured BaseURI (BASURI) - Provides common utilities used
 * across all API test cases - Ensures request object is always available
 * (null-safe)
 *
 * Author : Velmurugan / Automation Test Engineer Created On : 2025
 * ===============================================================
 */
public class BaseClass {

  /** Base URI for all API calls */
  public static final String BASURI = "https://www.omrbranch.com";

  /** Stores configuration properties loaded once */
  protected static Properties properties;

  /** RequestSpecification object for building API request */
  protected RequestSpecification reqSpec;

  /** Response object to hold server response */
  protected Response response;

  // ===========================================================
  // STATIC BLOCK — RUNS ONLY ONCE WHEN CLASS LOADED TO JVM
  // ===========================================================

  /**
   * Static Initialization: 1. Initializes Rest-Assured BaseURI. 2. Loads
   * Config.properties only once during framework startup.
   */
  static {
    try {
      // Initialize base URI
      RestAssured.baseURI = BASURI;
      System.out.println("BASURI Initialized: " + BASURI);

      // Load config file once
      properties = new Properties();
      String configPath = System.getProperty("user.dir") + "\\config\\Config.properties";
      properties.load(new FileInputStream(configPath));
      System.out.println("Config Loaded Successfully!");

    } catch (Exception e) {
      System.err.println("⚠ Error during static initialization: " + e.getMessage());
    }
  }

  // ===========================================================
  // PROPERTY ACCESS
  // ===========================================================

  /**
   * Fetches a value from Config.properties.
   *
   * @param key Property key
   * @return Property value as String
   */
  public static String getProperty(String key) {
    return properties.getProperty(key);
  }

  // ===========================================================
  // REQUEST INITIALIZATION
  // ===========================================================

  /**
   * Initializes Rest-Assured RequestSpecification. Must be called before adding
   * headers or payload.
   */
  public void initRequest() {
    reqSpec = RestAssured.given();
  }

  /**
   * Ensures RequestSpecification is initialized before using it. Prevents
   * NullPointerException if initRequest() was missed.
   */
  public void ensureRequestInitialized() {
    if (reqSpec == null) {
      reqSpec = RestAssured.given();
    }
  }
  // ===========================================================
  // HEADER UTILITIES
  // ===========================================================

  /**
   * Adds a single header to the request.
   *
   * @param key   Header name
   * @param value Header value
   */
  public void addHeader (String key, String value) {
    ensureRequestInitialized();
    reqSpec.header(key, value);
  }  
     public  void addBasicAuth(String userName,String password) {
      ensureRequestInitialized();
      reqSpec.auth().preemptive().basic(userName, password);
	}
  public void addFromData(String key,File file) {
	  ensureRequestInitialized();
	  reqSpec.multiPart(key,file);
	  
}
  

  /**
   * Adds multiple headers to the request.
   *
   * @param headers Rest-Assured Headers object
   */
  public void addHeaders(Headers headers) {
    ensureRequestInitialized();
    reqSpec.headers(headers);
  }

  // ===========================================================
  // PAYLOAD SUPPORT
  // ===========================================================

  /**
   * Adds JSON String body to the request.
   *
   * @param body JSON payload as String
   */
  public void addPayload(String body) {
    ensureRequestInitialized();
    reqSpec.body(body);
  }
  public void addPayload(Object body) {
	    ensureRequestInitialized();
	    reqSpec.body(body);
	  }

  // ===========================================================
  // HTTP REQUEST EXECUTION
  // ===========================================================

  /**
   * Sends an HTTP request based on type and endpoint.
   *
   * @param type     HTTP method ("GET", "POST", etc.)
   * @param endpoint API endpoint (relative URL)
   * @return Response returned from server
   */
  public Response sendRequest(String type, String endpoint) {

    ensureRequestInitialized();
    type = type.toUpperCase();

    switch (type) {
    case "GET":
      response = reqSpec.get(endpoint);
      break;
    case "POST":
      response = reqSpec.post(endpoint);
      break;
    case "PUT":
      response = reqSpec.put(endpoint);
      break;
    case "PATCH":
      response = reqSpec.patch(endpoint);
      break;
    case "DELETE":
      response = reqSpec.delete(endpoint);
      break;
    default:
      throw new IllegalArgumentException("Invalid HTTP Method: " + type);
    }

    return response;
  }

  // ===========================================================
  // RESPONSE HANDLING
  // ===========================================================

  /**
   * Retrieves and prints the HTTP status code of a response.
   *
   * @param response Response object
   * @return Status code as integer
   */
  public int getStatusCode(Response response) {
    int statusCode = response.getStatusCode();
    System.out.println("Status Code : " + statusCode);
    return statusCode;
  }

  /**
   * Returns the raw response body as a String.
   *
   * @param response Response object
   * @return Response body as String
   */
  public String getResBodyAsString(Response response) {
    return response.getBody().asString();
  }

  /**
   * Returns formatted (pretty) JSON response.
   *
   * @param response Response object
   * @return Pretty-printed JSON String
   */
  public String getResBodyAsPrettyString(Response response) {
    return response.getBody().asPrettyString();
  }

  /**
   * Extracts a value using JSONPath expression.
   *
   * @param response Response object
   * @param exp      JSONPath expression
   * @return Extracted value as Object
   */
  public String getJsonPath(Response response, String exp) {
    return response.jsonPath().get(exp).toString();
  }

  // ===========================================================
  // LOGGING SUPPORT
  // ===========================================================

  /**
   * Logs the current request details (headers, payload, etc.)
   */
  public void logRequest() {
    ensureRequestInitialized();
    reqSpec.log().all();
  }

  /**
   * Logs the API response (status, headers, body)
   */
  public void logResponse() {
    if (response != null) {
      response.then().log().all();
    }
  }
}
