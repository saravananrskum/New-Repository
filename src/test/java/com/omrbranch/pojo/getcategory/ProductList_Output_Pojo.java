package com.omrbranch.pojo.getcategory;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductList_Output_Pojo {
	
	 public int status;
	    public String message;
	    public String currency;
	    public ArrayList<Datum_Product> data;
	    public String banner;
	    public int cart_count;

}
