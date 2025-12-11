package com.omrbranch.ra;

	import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

	public class ApiChaining3 {
		RequestSpecification reqsec;
		static Response response;
		static Object flightId;
		
		public void listflight() {
			
		
		RequestSpecification reqsec;

		reqsec = RestAssured.given();

		reqsec = reqsec.header("Content-Type", "application/json");

		Response response = reqsec.get("https://www.omrbranch.com/api/flights?page=1");


		 Object obj= response.jsonPath().get("data[0].id");		 
	        String flightId = obj.toString();
	        System.out.println(flightId);
		
		}
		
		 
		 
			public  void singleflight()  {
				RequestSpecification reqsec;

				reqsec = RestAssured.given();

				Response response = reqsec.get("https://www.omrbranch.com/api/flight/58806");

				int statusCode = response.getStatusCode();
				System.out.println(statusCode);
			
				   Object obj= response.jsonPath().get("data.id");		 
			        flightId = obj.toString();
			        System.out.println(flightId);
				
				
			}
		
	
			public void createfligth()  {
				

				reqsec = RestAssured.given();

				reqsec = reqsec.header("Content-Type", "application/json");
				
			reqsec	=reqsec.body("{\r\n"
						+ "    \"flightName\": \"AirIndia\",\r\n"
						+ "    \"Country\": \"India\",\r\n"
						+ "    \"Destinations\": \"87\",\r\n"
						+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
						+ "}");

				 response = reqsec.post("https://www.omrbranch.com/api/flights");

			
				Object obj= response.jsonPath().get("data.id");		 
		        flightId = obj.toString();
		        System.out.println(flightId);
				
				
			}
			public   void put() {
			

				reqsec = RestAssured.given();

				reqsec = reqsec.header("Content-Type", "application/json");
				
			reqsec	=reqsec.body("{\r\n"
						+ "    \"flightName\": \"AirAsia\",\r\n"
						+ "    \"Country\": \"India\",\r\n"
						+ "    \"Destinations\": \"87\",\r\n"
						+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
						+ "}");

			   response = reqsec.put("https://www.omrbranch.com/api/flight/"+flightId);
			   Object obj= response.jsonPath().get("data.id");		 
		        flightId = obj.toString();
		        System.out.println(flightId);
			

			
			}
			public  void patch() {
				

				reqsec = RestAssured.given();

				reqsec = reqsec.header("Content-Type", "application/json");
				
			reqsec	=reqsec.body("{\r\n\"Destinations\": \"33\"\r\n}");

				 response = reqsec.patch("https://www.omrbranch.com/api/flight/"+flightId);
				  Object obj= response.jsonPath().get("data[0].id");		 
			        flightId = obj.toString();
			        System.out.println(flightId);
				
			}
			public  void delete() {
				

				reqsec = RestAssured.given();

				reqsec = reqsec.header("Content-Type", "application/json");
				 response = reqsec.delete("https://www.omrbranch.com/api/flight/"+flightId);
		          int statusCode = response.getStatusCode();
		          System.out.println(statusCode);
				System.out.println("-----------DELETED-----------");
				
			}
				
			
			
			
		public static void main(String[] args)  {
			ApiChaining3 ap=new ApiChaining3();
		
			ap.listflight();
			ap.singleflight();
			ap.createfligth();
			ap.put();
			ap.patch();
			ap.delete();
			
		}
	}



