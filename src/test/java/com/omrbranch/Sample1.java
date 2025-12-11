package com.omrbranch;
import java.io.IOException;
import java.util.ArrayList;
import java.io.File;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.omrbranch.pojo.datas.Datum;
import com.omrbranch.pojo.datas.Employee;
import com.omrbranch.pojo.datas.Support;

public class Sample1 {
	
	public static void main(String[] args) throws StreamReadException, DatabindException,IOException{
		
		
		
		ObjectMapper mapper= new ObjectMapper();
		
		Employee employee=mapper.readValue(new File("C:\\Users\\RAMKUMAR GANESAN\\eclipse-workspace\\APIJson2\\src\\test\\resources\\Mapper.json"),Employee.class);
		
		int page=employee.getPage();		
		System.out.println(page);
		int perpage=employee.getPer_page();		
		System.out.println(perpage);
		int total=employee.getTotal();		
		System.out.println(total);
		int total_pages = employee.getTotal_pages();
		System.out.println(total_pages);
		
		
		ArrayList<Datum> data = employee.getData();
		for (Datum datum : data) {
			System.out.println(datum.getId());
			System.out.println(datum.getFlightName());
			System.out.println(datum.getDestinations());
			System.out.println(datum.getCountry());
			System.out.println(datum.getuRL());		
		}
		
		
		Support support = employee.getSupport();
		System.out.println(support.getText());
		System.out.println(support.getUrl());

		
	}

}
