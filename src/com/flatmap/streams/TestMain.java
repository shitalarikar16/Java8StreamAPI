package com.flatmap.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestMain {
	public static void main(String[] args) {
		
	
	List<Order> order1= Arrays.asList(
			new Order("A101", "mouse"), 
			new Order("A102", "keyboard"));
	
	List<Order> order2 = Arrays.asList(
			new Order("A103", "pendrive"), 
			new Order("A104", "printer"));
	
	List<Customer> customerList = Arrays.asList(
			new Customer("C101", "shital", order1),
			new Customer("C102", "aditi", order2));
	

	List<Order> finalList = customerList.stream().flatMap(s -> s.getOrders().stream()).collect(Collectors.toList());
	System.out.println(finalList);
	

}
}