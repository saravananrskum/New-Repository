package com.omrbranch.changeprofilepic;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.changeprofilepic.ChangeProfilePic_Output_Pojo;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class ChangeProfilePic extends BaseClass {
	String logtoken;
	public void postmanLogin() {
		
		initRequest();
		addHeader("accept", "application/json");
		addBasicAuth("saravananrskum@gmail.com", "Sarasuganya@949");
		Response response = sendRequest("POST", "/api/postmanBasicAuthLogin");
	
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		
		PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response.as(PostmanBasicAuthLogin_Output_Pojo.class);
		String first_name = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
		System.out.println(first_name);
		
		 logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
		//System.out.println(logtoken);
		 
		 
	
	}
	
	public void addProfilePic() {
		
		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "multipart/form-data");

		stHeader.add(h1);
		stHeader.add(h2);
		stHeader.add(h3);
		Headers headers = new Headers(stHeader);
		addHeaders(headers);
		
		addFromData("profile_picture", new File("C:\\Users\\RAMKUMAR GANESAN\\eclipse-workspace\\APIJson2\\ProfilePic\\OIP.jpeg"));
		
		Response response = sendRequest("Post", "/api/changeProfilePic");
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		//System.out.println(resBodyAsPrettyString);
		
		
		
		ChangeProfilePic_Output_Pojo changeProfilePic_Output_Pojo=response.as(ChangeProfilePic_Output_Pojo.class);
		String message = changeProfilePic_Output_Pojo.getMessage();
		System.out.println(message);

	}
	
	public static void main(String[] args) {
		ChangeProfilePic changeProfilePic=new ChangeProfilePic();
		
		changeProfilePic.postmanLogin();
		changeProfilePic.addProfilePic();
	}

}
