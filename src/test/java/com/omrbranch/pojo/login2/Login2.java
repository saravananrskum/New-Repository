package com.omrbranch.pojo.login2;

import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class Login2 extends BaseClass {
	
	public void loginwithAPIKey() {
		
		initRequest();
		ensureRequestInitialized();
	     List<Header> header= new ArrayList<>();
	     Header h1=new Header("accept", "application/json");
	     Header h2=new Header("Content-Type", "application/json");
	     
	     header.add(h1);
	     header.add(h2);
	     
	     Headers headers=new Headers(header);
	     addHeaders(headers);
	     
		
	//	addHeader("Content-Type", "application/json");
		//addHeader("api_key", "XYZ3366stu24495");
//		String jsonbody= "{\"api_key\":\"XYZ3366stu24495\"}";
//		addPayload(jsonbody);
		
	//	addPayload("{\"api_key\":\"XYZ3366stu24495\"}");
		
		addPayload("{\r\n"
				+ "  \"api_key\": \"XYZ3366stu24495\",\r\n"
				+ "  \"device_id\": \"null\",\r\n"
				+ "  \"device_type\": \"null\",\r\n"
				+ "  \"device_token\": \"null\"\r\n"
				+ "}");


		Response response = sendRequest("POST", "/api/loginWithApiKey");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		System.out.println(resBodyAsPrettyString);
		
	 
	 
	}
	public static void main(String[] args) {
		Login2 login=new Login2();
		login.loginwithAPIKey();
	}

}
