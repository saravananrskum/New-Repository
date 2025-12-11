package com.omrbranch;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Sample {

	public static void main(String[] args) throws IOException, ParseException {
		JSONParser jsonParser=new JSONParser();
		Object object = jsonParser.parse(new FileReader("C:\\Users\\RAMKUMAR GANESAN\\eclipse-workspace\\APIJson\\src\\main\\resources\\Employee.json"));
        System.out.println(object);
        
        JSONObject jsonObject= (JSONObject)object;
        
        Object name= jsonObject.get("name");
        System.out.println(name);
        Object phoneNo=jsonObject.get("phoneNumber");
        System.out.println(phoneNo);
	}

}
