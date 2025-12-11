package com.omrbranch.pojo.getorderdetails;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetOrderDetails_Output_Pojo {
	
	  public int status;
	    public String message;
	    public String currency;
	    public Data_Getorder data;
	    public ArrayList<Calendar_getorder> calendar;
	    public String current_date;
	    public ArrayList<Product_order> products;

}
