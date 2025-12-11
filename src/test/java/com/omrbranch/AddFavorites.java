package com.omrbranch;

import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.addtocart.AddToCart_Input_Pojo;
import com.omrbranch.pojo.cancelorder.CancelOrder_Input_Pojo;
import com.omrbranch.pojo.createorder.CreateOrder_Input_Pojo;
import com.omrbranch.pojo.createorder.CreateOrder_Output_Pojo;
import com.omrbranch.pojo.createorder.Data_Createorder;
import com.omrbranch.pojo.getcart.Datum_Getcart;
import com.omrbranch.pojo.getcart.GetCartItems_Output_Pojo;
import com.omrbranch.pojo.getcategory.ChildCatList;
import com.omrbranch.pojo.getcategory.Datum_Cat;
import com.omrbranch.pojo.getcategory.Datum_Product;
import com.omrbranch.pojo.getcategory.GetCategoryList_Output_Pojo;
import com.omrbranch.pojo.getcategory.ProductList_Input_Pojo;
import com.omrbranch.pojo.getcategory.ProductList_Output_Pojo;
import com.omrbranch.pojo.getcategory.Variation;
import com.omrbranch.pojo.getorderdetails.Data_Getorder;
import com.omrbranch.pojo.getorderdetails.GetOrderDetails_Output_Pojo;
import com.omrbranch.pojo.getorderdetails.Product_order;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;
import com.omrbranch.pojo.managefav.ManageFavorite_Input_Pojo;
import com.omrbranch.pojo.managefav.ManageFavorite_Output_Pojo;
import com.omrbranch.pojo.setaddress.SetAddress_Input_Pojo;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class AddFavorites extends BaseClass  {
	String logtoken;
	String StingFid;
	String stringproductid;
	String stringvariationid;
	String cartids;
	String retrievedAddressId;
    String stringorderid;
    String stringofItemid;
    String order_no;

	private Address addres = new Address();

	public void getcategorylist() {

		initRequest();
		addHeader("accept", "application/json");
		sendRequest("GEt", "/api/categoryList");

		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		GetCategoryList_Output_Pojo getCategoryList_Output_Pojo = response.as(GetCategoryList_Output_Pojo.class);
		String message = getCategoryList_Output_Pojo.getMessage();
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		// System.out.println(resBodyAsPrettyString);

		ArrayList<Datum_Cat> data = getCategoryList_Output_Pojo.getData();
		for (Datum_Cat catList : data) {

			String name = catList.getName();
			if (name.equals("Grocery")) {
				int Gid = catList.getId();
				System.out.println(Gid);
				ArrayList<ChildCatList> child_cat_list = catList.getChild_cat_list();
				for (ChildCatList Furitid : child_cat_list) {
					String FNname = Furitid.getName();
					if (FNname.equals("Fruit & Nuts")) {
						int Fid = Furitid.getId();
						System.out.println(Fid);
						StingFid = String.valueOf(Fid);
						break;
					}

				}
			}
		}
	}

	public void getProductList() {

		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");

		stHeader.add(h1);
		stHeader.add(h2);
		Headers headers = new Headers(stHeader);
		addHeaders(headers);

		ProductList_Input_Pojo productList_Input_Pojo = new ProductList_Input_Pojo(StingFid, "0");
		addPayload(productList_Input_Pojo);
		Response response = sendRequest("Post", "/api/productList");
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		// System.out.println(resBodyAsPrettyString);
		ProductList_Output_Pojo productList_Output_Pojo = response.as(ProductList_Output_Pojo.class);
		ArrayList<Datum_Product> data = productList_Output_Pojo.getData();
		for (Datum_Product FirstId : data) {
			String product_code = FirstId.getProduct_code();
			if (product_code.equals("PROD8216")) {
				int id = FirstId.getId();
				stringproductid = String.valueOf(id);
				System.out.println(stringproductid);

			}
			String name = FirstId.getName();
			if (name.equals("Nuts & Seeds - Raw Peanut")) {
				ArrayList<Variation> variations = FirstId.getVariations();
				for (Variation thirdid : variations) {
					String specifications = thirdid.getSpecifications();
					if (specifications.equals("1 kg")) {
						int Finalid = thirdid.getId();
						stringvariationid = String.valueOf(Finalid);
						System.out.println(stringvariationid);
						break;

					}

				}

			}

		}

	}

	public void manageFavorite() {

		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");

		stHeader.add(h1);
		stHeader.add(h2);
		stHeader.add(h3);
		Headers headers = new Headers(stHeader);
		addHeaders(headers);

		ManageFavorite_Input_Pojo manageFavorite_Input_Pojo = new ManageFavorite_Input_Pojo(stringproductid,
				stringvariationid);
		addPayload(manageFavorite_Input_Pojo);
		Response response = sendRequest("Post", "/api/manageUserFavourite");
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		// System.out.println(resBodyAsPrettyString);
		ManageFavorite_Output_Pojo manageFavorite_Output_Pojo = response.as(ManageFavorite_Output_Pojo.class);
		String message = manageFavorite_Output_Pojo.getMessage();
		// System.out.println(message);

	}

	public void getUserFav() {

		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);

		stHeader.add(h1);
		stHeader.add(h2);

		Headers headers = new Headers(stHeader);
		addHeaders(headers);

		Response response = sendRequest("Get", "/api/getUserFavourites");
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		// System.out.println(resBodyAsPrettyString);
		ManageFavorite_Output_Pojo manageFavorite_Output_Pojo = response.as(ManageFavorite_Output_Pojo.class);
		String message = manageFavorite_Output_Pojo.getMessage();
		System.out.println(message);

	}

	public void addToCart() {
		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");

		stHeader.add(h1);
		stHeader.add(h2);
		stHeader.add(h3);
		Headers headers = new Headers(stHeader);
		addHeaders(headers);

		AddToCart_Input_Pojo addToCart_Input_Pojo = new AddToCart_Input_Pojo(stringproductid, stringvariationid,
				"plus");
		addPayload(addToCart_Input_Pojo);

		Response response = sendRequest("Post", "/api/addToCart");
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		// System.out.println(resBodyAsPrettyString);

	}

	public void getCartItems() {

		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);

		stHeader.add(h1);
		stHeader.add(h2);

		Headers headers = new Headers(stHeader);
		addHeaders(headers);

		Response response = sendRequest("Get", "/api/getCartItems");
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		GetCartItems_Output_Pojo getCartItems_Output_Pojo = response.as(GetCartItems_Output_Pojo.class);
		ArrayList<Datum_Getcart> data = getCartItems_Output_Pojo.getData();
		for (Datum_Getcart cartid : data) {
			int id = cartid.getProduct_id();
			String prdid = String.valueOf(id);
			if (prdid.equals(stringproductid)) {
				int cartid1 = cartid.getCart_id();
				cartids = String.valueOf(cartid1);
				System.out.println("Cart Id is:" + cartids);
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
	
	public void getAddressId() {
		addres.logtoken = this.logtoken;
		
		addres.getStateList();
		addres.getCityList();
		addres.adduserAddress();
		   retrievedAddressId = addres.getNewAddressId(); 
	
		  System.out.println("new address id is:"+ retrievedAddressId);
	

	}
	public void setAddress() {
		
		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");

		stHeader.add(h1);
		stHeader.add(h2);
		stHeader.add(h3);
		Headers headers = new Headers(stHeader);
		addHeaders(headers);
		
		SetAddress_Input_Pojo setAddress_Input_Pojo=new SetAddress_Input_Pojo(retrievedAddressId,cartids);
		addPayload(setAddress_Input_Pojo);
		
		Response response= sendRequest("post", "/api/setAddress");
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		System.out.println(resBodyAsPrettyString);
		
		

	}
	public void createOrder() {
		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");

		stHeader.add(h1);
		stHeader.add(h2);
		stHeader.add(h3);
		Headers headers = new Headers(stHeader);
		addHeaders(headers);
		
		CreateOrder_Input_Pojo createOrder_Input_Pojo=new CreateOrder_Input_Pojo("debit_card", "5555555555552222", "visa", "2026", "03", "123");
		addPayload(createOrder_Input_Pojo);
		Response response = sendRequest("post", "/api/createOrder");
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
		CreateOrder_Output_Pojo createOrder_Output_Pojo=response.as(CreateOrder_Output_Pojo.class);
		 int order_id = createOrder_Output_Pojo.getOrder_id();
		
		 stringorderid = String.valueOf(order_id);
		 System.out.println("Order ID is:"+stringorderid);
		 
	
		Data_Createorder data = createOrder_Output_Pojo.getData();
		String order_code = data.getOrder_code();
		System.out.println("Order Code is:"+order_code);

	}
	
	
	public void getOrderDetails() {
		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "*/*");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);

		stHeader.add(h1);
		stHeader.add(h2);

		Headers headers = new Headers(stHeader);
		addHeaders(headers);
 
       Response response = sendRequest("Get", "/api/getOrderDetails?order_id="+stringorderid);
       int statusCode = response.getStatusCode();
       System.out.println(statusCode);
       String resBodyAsPrettyString = getResBodyAsPrettyString(response);
       System.out.println(resBodyAsPrettyString);
       GetOrderDetails_Output_Pojo getOrderDetails_Output_Pojo=response.as(GetOrderDetails_Output_Pojo.class);
       Data_Getorder data = getOrderDetails_Output_Pojo.getData();
        order_no = data.getOrder_no();
       System.out.println(order_no);
       ArrayList<Product_order> products = getOrderDetails_Output_Pojo.getProducts();
       for (Product_order product_order : products) {
    	   
    	   int id = product_order.getId();
    	   stringofItemid = String.valueOf(id);
    	   System.out.println(stringofItemid);
		
	}
       
       
       
       

		
	}
	public void Cancelorder() {
		
		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");

		stHeader.add(h1);
		stHeader.add(h2);
		stHeader.add(h3);
		Headers headers = new Headers(stHeader);
		addHeaders(headers);
		
		CancelOrder_Input_Pojo cancelOrder_Input_Pojo=new CancelOrder_Input_Pojo(stringorderid);
		addPayload(cancelOrder_Input_Pojo);
		
		
		Response response = sendRequest("Post", "/api/cancelOrder");
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
		
		
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		System.out.println(resBodyAsPrettyString);

	}
	
	public void trackorder() {
		
		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);

		stHeader.add(h1);
		stHeader.add(h2);

		Headers headers = new Headers(stHeader);
		addHeaders(headers);
//       TrackOrder_Input_Pojo trackOrder_Input_Pojo=new TrackOrder_Input_Pojo(stringorderid,stringofItemid);
//       addPayload(trackOrder_Input_Pojo);
       Response response = sendRequest("Get","/api/trackOrder/" + stringorderid + "/" + stringofItemid);
       int statusCode = response.getStatusCode();
       System.out.println(statusCode);
       String resBodyAsPrettyString = getResBodyAsPrettyString(response);
       System.out.println(resBodyAsPrettyString);
		
       
      
		

	}
	
	public void trackorderNo() {
		
		initRequest();
		List<Header> stHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");

		stHeader.add(h1);
		stHeader.add(h2);
		stHeader.add(h3);
		Headers headers = new Headers(stHeader);
		addHeaders(headers);
		
		Response response = sendRequest("Post", "/api/trackOrderNo?order_no="+order_no);
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		System.out.println(resBodyAsPrettyString);
		
		

	}
	


	public static void main(String[] args) {
		AddFavorites addf = new AddFavorites();
		addf.postmanLogin();
		addf.getAddressId();
		addf.getcategorylist();
		addf.getProductList();
		addf.manageFavorite();
		addf.getUserFav();
		addf.addToCart();
		addf.getCartItems();
		addf.setAddress();
		addf.createOrder();
		addf.getOrderDetails();
		addf.trackorder();
		addf.trackorderNo();
		addf.Cancelorder();
		

	}

}
