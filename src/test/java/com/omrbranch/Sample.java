package com.omrbranch;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Sample {

	
	
	
	public static void main(String[] args) throws IOException, ParseException {
		JSONParser jsonParser=new JSONParser();
		Object object = jsonParser.parse(new FileReader("C:\\Users\\RAMKUMAR GANESAN\\eclipse-workspace\\APIJson2\\src\\test\\resources\\Employee.json"));
        System.out.println(object);
        
        JSONObject jsonObject= (JSONObject)object;
      
        Object object2 = jsonObject.get("data");        
        System.out.println("Data"+object2);
        System.out.println();
        
        
        
        JSONObject jsonObject2= (JSONObject)object2;
        
        Object id = jsonObject2.get("id");
        System.out.println(id);
        Object filghtname = jsonObject2.get("flightName");
        System.out.println(filghtname);
        Object country = jsonObject2.get("Country");
        System.out.println(country);
        Object Destinations = jsonObject2.get("Destinations");
        System.out.println(Destinations);
        Object url = jsonObject2.get("URL");
        System.out.println(url);
        Object createdDate = jsonObject2.get("Created_Date");
        System.out.println(createdDate);
        Object updatedDate = jsonObject2.get("Updated_Date");
        System.out.println(updatedDate);

        Object object3 = jsonObject.get("support");
        System.out.println("Support"+object3);
        
        JSONObject jsonObject3=(JSONObject)object3;
         Object URL = jsonObject3.get("url");
         System.out.println(URL);
         Object text = jsonObject3.get("text");
         System.out.println(text);
	}}


 	  	 	