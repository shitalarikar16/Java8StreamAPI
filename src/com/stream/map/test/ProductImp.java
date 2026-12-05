package com.stream.map.test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class ProductImp {
	
	public static void main(String[] args) {
		List<Product> productList = Arrays.asList(new Product(101, "Laptop"), new Product(102, "Keyboard"));
		List<ProductDTO> productDtoList = productList.stream().map(p -> new ProductDTO(p.ProductName)).collect(Collectors.toList());
		System.out.println(productDtoList);
	}

}
