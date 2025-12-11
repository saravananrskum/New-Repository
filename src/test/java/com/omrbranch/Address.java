package com.omrbranch;

import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.adduseraddress.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.adduseraddress.AddUserAddress_Output_Pojo;
import com.omrbranch.pojo.adduseraddress.Datum_2;
import com.omrbranch.pojo.adduseraddress.Getaddress_Output_Pojo;
import com.omrbranch.pojo.citylist.CityList_Input_Pojo;
import com.omrbranch.pojo.citylist.CityList_Output_Pojo;
import com.omrbranch.pojo.citylist.Datum_City;
import com.omrbranch.pojo.delete.DeleteAddress_Input_Pojo;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;
import com.omrbranch.pojo.statelist.Datum;
import com.omrbranch.pojo.statelist.StateList_Output_Pojo;
import com.omrbranch.pojo.update.UpdateAddress_Input_Pojo;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class Address extends BaseClass {
	String logtoken;
	int stateIdNum;
	int cityidy;
	String stateIdText;
	int address_id;
	String newAddressid;
	
	public void adduserAddress() {
		initRequest();

		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer "+logtoken);
		Header h3 = new Header("Content-Type", "application/json");


		stHeader.add(h1);
		stHeader.add(h2);
		stHeader.add(h3);
		Headers headers = new Headers(stHeader);
		addHeaders(headers);
		
		AddUserAddress_Input_Pojo addUserAddress_Input_Pojo=new AddUserAddress_Input_Pojo("saravanan", "Rajasekaran", "9677902010", "1/198 Ganapathy Nagar", stateIdNum, cityidy, 101, "612001", "Kumbakonam", "Home");
		addPayload(addUserAddress_Input_Pojo);
		Response response = sendRequest("POST", "/api/addUserAddress");
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		System.out.println(resBodyAsPrettyString);
        AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);
         address_id = addUserAddress_Output_Pojo.getAddress_id();
        System.out.println(address_id);
      newAddressid=  String.valueOf(address_id);
      
  
	   
		

	}
	public void getAddress() {
		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer "+logtoken);
		stHeader.add(h1);
		stHeader.add(h2);
	
		Headers headers = new Headers(stHeader);
		addHeaders(headers);
		Response response = sendRequest("GEt", "/api/getUserAddress");
		//String resBodyAsPrettyString = getResBodyAsPrettyString(response);
	//	System.out.println(resBodyAsPrettyString);
		Getaddress_Output_Pojo getaddress_Output_Pojo= response.as(Getaddress_Output_Pojo.class);
		ArrayList<Datum_2> data = getaddress_Output_Pojo.getData();
		for (Datum_2 addressId : data) {
			int id = addressId.getId();
			String string = String.valueOf(id);
			if (string.equals(newAddressid)) {
				System.out.print(addressId);
				break;
			}
			
		}
		

	}


	public void updateAddress() {
		
		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer "+logtoken);
		Header h3 = new Header("Content-Type", "application/json");

		stHeader.add(h1);
		stHeader.add(h2);
		stHeader.add(h3);
		Headers headers = new Headers(stHeader);
		addHeaders(headers);
	UpdateAddress_Input_Pojo updateAddress_Input_Pojo=new UpdateAddress_Input_Pojo(newAddressid, "Shaul", "Ahameeeed", "9339595959", "pallavaram", stateIdNum, cityidy, 101, stateIdText, "Pallavaram", "Home");
	addPayload(updateAddress_Input_Pojo);
		Response response = sendRequest("PUT", "/api/updateUserAddress");
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		System.out.println(resBodyAsPrettyString);

	}
	
	public void deleteAddress() {
		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer "+logtoken);
		Header h3 = new Header("Content-Type", "application/json");

		stHeader.add(h1);
		stHeader.add(h2);
		stHeader.add(h3);
		Headers headers = new Headers(stHeader);
		addHeaders(headers);
		DeleteAddress_Input_Pojo deleteAddress_Input_Pojo=new DeleteAddress_Input_Pojo(newAddressid);
		addPayload(deleteAddress_Input_Pojo);
		Response response = sendRequest("DELETE", "/api/deleteAddress");
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		System.out.println(resBodyAsPrettyString);
		
		

	}

	public void getCityList() {
		initRequest();

		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");

		stHeader.add(h1);
		stHeader.add(h2);
		Headers headers = new Headers(stHeader);
		addHeaders(headers);

		CityList_Input_Pojo cityList_Input_Pojo = new CityList_Input_Pojo(stateIdText);
		addPayload(cityList_Input_Pojo);

		Response response = sendRequest("POST", "/api/cityList");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

//		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
//		System.out.println(resBodyAsPrettyString);

		CityList_Output_Pojo cityList_Output_Pojo = response.as(CityList_Output_Pojo.class);
		ArrayList<Datum_City> cityid = cityList_Output_Pojo.getData();

		for (Datum_City each_city : cityid) {
			String cityName = each_city.getName();
			if (cityName.equals("Kumbakonam")) {
			 cityidy = each_city.getId();
				System.out.println(cityidy);
				break;

			}
			
		}

	}

	public void getStateList() {
		initRequest();
		addHeader("accept", "application/json");
		Response response = sendRequest("GET", "/api/stateList");

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
//		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
//		System.out.println(resBodyAsPrettyString);

		// logResponse();
		StateList_Output_Pojo stateList_Output_Pojo = response.as(StateList_Output_Pojo.class);
		//String message = stateList_Output_Pojo.getMessage();
		ArrayList<Datum> stateList = stateList_Output_Pojo.getData();

		for (Datum eachstate : stateList) {
			String stateName = eachstate.getName();
			if (stateName.equals("Tamil Nadu")) {
				 stateIdNum = eachstate.getId();
				System.out.println(stateIdNum);
				stateIdText = String.valueOf(stateIdNum);

				break;

			}

		}

	}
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
	
	  public String getNewAddressId() {
	        return this.newAddressid;
	    }
	  
	  

	public static void main(String[] args) {

		Address address = new Address();
		
		address.postmanLogin();
		address.getStateList();
		address.getCityList();
		address.adduserAddress();
		address.getAddress();
		address.updateAddress();
		address.deleteAddress();
	}

}
