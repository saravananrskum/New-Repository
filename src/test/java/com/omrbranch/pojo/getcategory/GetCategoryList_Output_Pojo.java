package com.omrbranch.pojo.getcategory;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetCategoryList_Output_Pojo {
	
	   public int status;
	    public String message;
	    public ArrayList<Datum_Cat> data;

}
