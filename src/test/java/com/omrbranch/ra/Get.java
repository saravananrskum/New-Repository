package com.omrbranch.ra;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Get {

	public static void main(String[] args) {
		RequestSpecification reqsec;

		reqsec = RestAssured.given();

		reqsec = reqsec.header("Content-Type", "application/json");

		Response response = reqsec.get("https://www.omrbranch.com/api/flight/57912");

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);

	}

}
