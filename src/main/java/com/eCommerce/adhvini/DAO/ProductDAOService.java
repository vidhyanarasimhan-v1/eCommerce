package com.eCommerce.adhvini.DAO;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.eCommerce.adhvini.Product;

@Component
public class ProductDAOService {
	
	private static List<Product> products=new ArrayList<Product>();
	
	static {
		products.add(new Product(1, "name", "desc", "category", 1, 400));
	}
	
	public List<Product> listAllProducts(){
		return products;
	}

}
