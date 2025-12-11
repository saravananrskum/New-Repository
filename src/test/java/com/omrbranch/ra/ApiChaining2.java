package com.omrbranch.ra;

import org.json.simple.parser.ParseException;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiChaining2 {
	
	 static Object flightId;
	 
	 
	public static void createfligth() throws ParseException {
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
		
		
//		JSONParser jsonparser=new JSONParser();
//		Object object = jsonparser.parse(asPrettyString);
//		 JSONObject jsonobject=(JSONObject)object;
//		 Object object2 = jsonobject.get("data");
//		 JSONObject jsonobject2=(JSONObject)object2;
		
		
		   Object obj= response.jsonPath().get("data.id");		 
	        flightId = obj.toString();
	        System.out.println(flightId);
		
		
	}
	
	public static void get() {
		RequestSpecification reqsec;

		reqsec = RestAssured.given();

		reqsec = reqsec.header("Content-Type", "application/json");

		Response response = reqsec.get("https://www.omrbranch.com/api/flight/"+flightId);
		
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);
		
	}
	
	public static  void put() {
		RequestSpecification reqsec;

		reqsec = RestAssured.given();

		reqsec = reqsec.header("Content-Type", "application/json");
		
	reqsec	=reqsec.body("{\r\n"
				+ "    \"flightName\": \"AirAsia\",\r\n"
				+ "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
				+ "}");

		Response response = reqsec.put("https://www.omrbranch.com/api/flight/"+flightId);

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);

	
	}
	
	public static void patch() {
		RequestSpecification reqsec;

		reqsec = RestAssured.given();

		reqsec = reqsec.header("Content-Type", "application/json");
		
	reqsec	=reqsec.body("{\r\n\"Destinations\": \"33\"\r\n}");

		Response response = reqsec.patch("https://www.omrbranch.com/api/flight/"+flightId);

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);
	}
	public static void delete() {
		RequestSpecification reqsec;

		reqsec = RestAssured.given();

		reqsec = reqsec.header("Content-Type", "application/json");
		Response response = reqsec.delete("https://www.omrbranch.com/api/flight/"+flightId);
          int statusCode = response.getStatusCode();
          System.out.println(statusCode);
		System.out.println("-----------DELETED-----------");
		
	}
	
public static void main(String[] args) throws ParseException {
ApiChaining2.createfligth();
ApiChaining2.get();
ApiChaining2.put();
ApiChaining2.patch();
ApiChaining2.delete();
	
	
}
	
	

}
