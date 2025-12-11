package com.omrbranch.pojo.managefav;

import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Datum_ManageFav {
	
	 private String image;
	    // ...

	    // Add this new field matching the JSON key "medium_image"
	    @JsonProperty("medium_image")
	    private String mediumImage; 

	    // Add the corresponding getter and setter
	    public String getMediumImage() {
	        return mediumImage;
	    }

	    public void setMediumImage(String mediumImage) {
	        this.mediumImage = mediumImage;
	    }

	
	 public int id;
	    public String product_code;
	    public String image1;
	    public String name;
	    public String description;
	    public String manage_stock;
	    public String quick_grab;
	    public String is_exclusive;
	    public String status;
	    public int cart_count;
	    public String price;
	    public String special_price;
	    public String original_special_price;
	    public int discount;
	    public ArrayList<String> product_variation_option;
	    public int product_variation_id;
	    public ArrayList<Variation_Manage> variations;
	    public int is_favorite;

}
