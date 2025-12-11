package com.omrbranch;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.omrbranch.pojo.datas.Datas;
import com.omrbranch.pojo.datas.Employee1;
import com.omrbranch.pojo.datas.Support1;

public class Sample3 {
	
	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		
		ObjectMapper mapper = new ObjectMapper();
         ArrayList<Datas> data= new ArrayList<>();
         Datas d1=new Datas("573","AirIndia","India","55","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
         Datas d2=new Datas("661","Indico","Dubai","67","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
         Datas d3=new Datas("663","AirIndia","India","31","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
         Datas d5=new Datas("675","AirIndia","India","87","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
         Datas d6=new Datas("695","AirCanada","India","87","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
         data.add(d1);
         data.add(d2);
         data.add(d3);
         data.add(d5);
         data.add(d6);
         
         Support1 s1=new Support1("https:www.omrbranch.com","For Joining Automation Course, Please Contact-Velmurugan");
      
         
        
         
		Employee1 employee= new Employee1("1","6","18597","3083",data,s1);
		
		mapper.writeValue(new File("C:\\Users\\RAMKUMAR GANESAN\\eclipse-workspace\\APIJson2\\src\\test\\resources\\Mapper3.json"),employee);
		System.out.println("Done...........");
		
		
		
	}

}
