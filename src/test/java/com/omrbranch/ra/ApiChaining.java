package com.omrbranch.ra;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiChaining {
	
	Object flightId;
	RequestSpecification reqsec;
	static Response response;
//	static String  flightId;
	
	static {
		RestAssured.baseURI="https://www.omrbranch.com/api";
		
	}
	
	public void createfligth() throws ParseException {
		

		reqsec = RestAssured.given();

		reqsec = reqsec.header("Content-Type", "application/json");
		
	reqsec	=reqsec.body("{\r\n"
				+ "    \"flightName\": \"AirIndia\",\r\n"
				+ "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
				+ "}");
		 response = reqsec.post("/flights");

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);
		
		
		JSONParser jsonparser=new JSONParser();
		Object object = jsonparser.parse(asPrettyString);
		 JSONObject jsonobject=(JSONObject)object;
		 Object object2 = jsonobject.get("data");
		 JSONObject jsonobject2=(JSONObject)object2;
		 
		 
		 
	        flightId = jsonobject2.get("id");
	        System.out.println(flightId);
		
		
	}
	
	public void get() {
		
		reqsec = RestAssured.given();

		reqsec = reqsec.header("Content-Type", "application/json");

		Response response = reqsec.get("/flight/"+flightId);
		
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);
		
	}
	
	public void put() {
		

		reqsec = RestAssured.given();

		reqsec = reqsec.header("Content-Type", "application/json");
		
	reqsec	=reqsec.body("{\r\n"
				+ "    \"flightName\": \"AirAsia\",\r\n"
				+ "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
				+ "}");

		Response response = reqsec.put("/flight/"+flightId);

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);

	
	}
	
	public void patch() {
		

		reqsec = RestAssured.given();

		reqsec = reqsec.header("Content-Type", "application/json");
		
	reqsec	=reqsec.body("{\r\n\"Destinations\": \"33\"\r\n}");

		Response response = reqsec.patch("/flight/"+flightId);

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);
	}
	public void delete() {
		

		reqsec = RestAssured.given();

		reqsec = reqsec.header("Content-Type", "application/json");
		Response response = reqsec.delete("/flight/"+flightId);
          int statusCode = response.getStatusCode();
          System.out.println(statusCode);
		System.out.println("-----------DELETED-----------");
		
	}
	
public static void main(String[] args) throws ParseException {
	ApiChaining ap=new ApiChaining();
	ap.createfligth();
	ap.get();
	ap.put();
	ap.patch();
	ap.delete();
	
	
}
	
	

}
