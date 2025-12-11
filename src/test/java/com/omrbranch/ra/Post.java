package com.omrbranch.ra;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Post {
	
	
	
	public static void main(String[] args) {
		RequestSpecification reqsec;

		reqsec = RestAssured.given();

		reqsec = reqsec.header("Content-Type", "application/json");
		
	reqsec	=reqsec.body("{\r\n"
				+ "    \"flightName\": \"AirIndia\",\r\n"
				+ "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
				+ "}");

		Response response = reqsec.post("https://www.omrbranch.com/api/flights");

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);

	}


}
