package com.omrbranch.pojo.datas;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Datum {
	
	public int id;
    public String flightName;
    @JsonProperty("Country") 
    public String country;
    @JsonProperty("Destinations") 
    public String destinations;
    @JsonProperty("URL") 
    public String uRL;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getFlightName() {
		return flightName;
	}
	public void setFlightName(String flightName) {
		this.flightName = flightName;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getDestinations() {
		return destinations;
	}
	public void setDestinations(String destinations) {
		this.destinations = destinations;
	}
	public String getuRL() {
		return uRL;
	}
	public void setuRL(String uRL) {
		this.uRL = uRL;
	}

}
