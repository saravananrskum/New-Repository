package com.omrbranch;



import com.omrbranch.baseclass.BaseClass;

import io.restassured.response.Response;

public class Sample5 extends BaseClass {
	String flightId;
	
	public void createFlight() {
		
		initRequest();
		addHeader("Content-Type", "application/json");
		addPayload("{\r\n"
				+ "    \"flightName\": \"AirIndia\",\r\n"
				+ "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
				+ "}");
		
		Response response= sendRequest("POST", "/api/flights");
		
		logResponse();
		flightId= getJsonPath(response, "data.id");
		System.out.println(flightId);
	
	}
	
	public  void get() {
		 initRequest();
		 addHeader("Content-Type", "application/json");
		 Response response= sendRequest("GET", "/api/flight/"+flightId);
		 logResponse();
		 System.out.println(response);
		
		
		

	}
	
	public  void put() {
		initRequest();
		addHeader("Content-Type", "application/json");
		addPayload("{\r\n"
				+ "    \"flightName\": \"AirSaravanan\",\r\n"
				+ "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": 68,\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
				+ "}");
		Response response= sendRequest("PUT", "/api/flight/"+flightId);
		logResponse();
		System.out.println(response);
		
	
	}
	public  void patch() {
		initRequest();
		addHeader("Content-Type", "application/json");
		addPayload("{\r\n\"Destinations\": \"786\"\r\n}");
		Response response=sendRequest("PATCH","/api/flight/"+flightId );
		logResponse();
		System.out.println(response);

	}
	public  void delete() {
		initRequest();
		addHeader("Content-Type", "application/json");
		Response response=sendRequest("DELETE", "/api/flight/"+flightId);
		System.out.println(response);
		logResponse();
		System.out.println("-----------DELETED-----------");
		

	}
	public static void main(String[] args) {
		Sample5 sample= new Sample5();
		sample.get();
		sample.put();
		sample.patch();
		sample.delete();
	}

}
