package com.omrbranch.ra;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Put {
	
	
	public static void main(String[] args) {
		RequestSpecification reqsec;

		reqsec = RestAssured.given();

		reqsec = reqsec.header("Content-Type", "application/json");
		
	reqsec	=reqsec.body("{\r\n"
				+ "    \"flightName\": \"AirAsia\",\r\n"
				+ "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
				+ "}");

		Response response = reqsec.put("https://www.omrbranch.com/api/flight/58086");

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);

	}

}
