package com.omrbranch.ra;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiChaining5 {
	
	public static void main(String[] args) {
		
		
		RequestSpecification reqspec;
		
		reqspec= RestAssured.given();
		
		reqspec.header("Content-Type","application/json");
		
		reqspec.body("\"{\\r\\n\"\r\n"
				+ "				+ \"    \\\"flightName\\\": \\\"AirIndia\\\",\\r\\n\"\r\n"
				+ "				+ \"    \\\"Country\\\": \\\"India\\\",\\r\\n\"\r\n"
				+ "				+ \"    \\\"Destinations\\\": \\\"87\\\",\\r\\n\"\r\n"
				+ "				+ \"    \\\"URL\\\": \\\"https:\\\\/\\\\/en.wikipedia.org\\\\/wiki\\\\/Air_India\\\"\\r\\n\"\r\n"
				+ "				+ \"}\"");
		
		System.out.println(reqspec.log().all());
		Response response= reqspec.post("https://www.omrbranch.com/api/flights");
		System.out.println(response.then().log().all());

		
		
		
	}

}
