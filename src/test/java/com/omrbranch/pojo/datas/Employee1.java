package com.omrbranch.pojo.datas;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee1 {
	
	public String page;
	public String per_page;
	public String total;
	public String total_page;
	public ArrayList<Datas> data;
	public Support1 support;

}
