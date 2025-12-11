package com.omrbranch.pojo.adduseraddress;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Getaddress_Output_Pojo {
	
	 public int status;
	    public String message;
	    public ArrayList<Datum_2> data;

}
