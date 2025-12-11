package com.omrbranch;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.omrbranch.pojo.Employee;

public class Sample1 {
	
	
	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		
		ObjectMapper mapper = new ObjectMapper();
		
		Employee employee= new Employee("saravanan","saravanan@gmail.com","Hexware",9677902010l,12);
		
		
		mapper.writeValue(new File ("C:\\Users\\RAMKUMAR GANESAN\\eclipse-workspace\\APIJson\\src\\test\\resources\\Employee1.json"), employee);
		
		
		
		
		
	}

}
