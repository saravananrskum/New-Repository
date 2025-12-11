package com.omrbranch;

import java.io.FileReader;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ListFlight {
	  public static void main(String[] args) throws IOException, ParseException {
		
		  JSONParser jsonParser=new JSONParser();
		Object object = jsonParser.parse(new FileReader("C:\\Users\\RAMKUMAR GANESAN\\eclipse-workspace\\APIJson2\\src\\test\\resources\\Listflight.json"));
		  System.out.println(object);
		  
		  JSONObject jsonObject=(JSONObject)object;
		  
		  Object page = jsonObject.get("page");
		  System.out.println(page);
		  Object perpage = jsonObject.get("per_page");
		  System.out.println(perpage);
		  Object total = jsonObject.get("total");
		  System.out.println(total);
		  Object total_pages = jsonObject.get("total_pages");
		  System.out.println(total_pages);
		  
		  Object data = jsonObject.get("data");
		  
		JSONArray array=(JSONArray)data;
		
		for (int i = 0; i <array.size() ; i++) {
			Object object2 = array.get(i);
			JSONObject jsonObject2=(JSONObject)object2;
			Object id = jsonObject2.get("id");
			System.out.println(id);
			Object flightName = jsonObject2.get("flightName");
			System.out.println(flightName);
			Object Country = jsonObject2.get("Country");
			System.out.println(Country);
			Object Destinations = jsonObject2.get("Destinations");
			System.out.println(Destinations);
			Object URL = jsonObject2.get("URL");
			System.out.println(URL);			
			
		}
		JSONObject jsonObject3=(JSONObject)object;
		Object support = jsonObject3.get("support");
		System.out.println(support);
		JSONObject jsonObject5=(JSONObject)support;
		Object url = jsonObject5.get("url");
		System.out.println(url);
		Object text = jsonObject5.get("text");
		System.out.println(text);
		
	  
	}
	
	
	
	
	
	
	

}
