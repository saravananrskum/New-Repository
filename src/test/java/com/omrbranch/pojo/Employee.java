package com.omrbranch.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
	
	public String name;
	public String email;
	public String company;
	public long   phoneNo;
	public int    empid;
	


}
