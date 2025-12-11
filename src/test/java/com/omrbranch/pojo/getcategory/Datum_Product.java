package com.omrbranch.pojo.getcategory;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Datum_Product {
	
	public int id;
    public String product_code;
    public String image;
    public String name;
    public String description;
    public String manage_stock;
    public String quick_grab;
    public String is_exclusive;
    public String status;
    public int cart_count;
    public ArrayList<Variation> variations;
    public String price;
    public String special_price;
    public String original_special_price;
    public int discount;
    public ArrayList<String> product_variation_option;
    public int product_variation_id;
    public int is_favorite;

}
