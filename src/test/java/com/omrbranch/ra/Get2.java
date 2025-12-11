package com.omrbranch.ra;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Get2 {
	
	
	public static void main(String[] args) throws ParseException {
		RequestSpecification reqsec;

		reqsec = RestAssured.given();

		reqsec = reqsec.header("Content-Type", "application/json");

		Response response = reqsec.get("https://www.omrbranch.com/api/flights?page=1");

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);
		
		
		
		JSONParser jsonparser=new JSONParser();
		Object object = jsonparser.parse(asPrettyString);
        JSONObject jsonobject=(JSONObject)object;
        Object page = jsonobject.get("page");
        System.out.println(page);
        
        Object object2 = jsonobject.get("data");
        JSONArray array= (JSONArray)object2;
        Object object3 = array.get(0);
        JSONObject jsonobject2=(JSONObject)object3;
        Object object4 = jsonobject2.get("Country");
        System.out.println(object4);
        
        
     
        
        
        
	}

}
