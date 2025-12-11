package com.omrbranch.pojo.getcategory;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor


public class Datum_Cat {
	
	 public int id;
	    public String name;
	    public String image;
	    public int subcategory_count;
	    public ArrayList<ChildCatList> child_cat_list;
	

}
