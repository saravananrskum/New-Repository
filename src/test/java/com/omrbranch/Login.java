package com.omrbranch;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;

import io.restassured.response.Response;

public class Login extends BaseClass {
	
	
	public void postmanLogin() {
		
		initRequest();
		addHeader("accept", "application/json");
		addBasicAuth("saravananrskum@gmail.com", "Sarasuganya@999");
		Response response = sendRequest("POST", "/api/postmanBasicAuthLogin");
	
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		
		PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response.as(PostmanBasicAuthLogin_Output_Pojo.class);
		String first_name = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
		System.out.println(first_name);
		
		String logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
		System.out.println(logtoken);
		
	
	
	}
	public static void main(String[] args) {
		Login login=new Login();
		login.postmanLogin();
	}

 

	

}