package com.flatmap.streams;

import java.util.List;

public class Customer {

	private String customerId;
	private String name;
	private List<Order> orders;

	public Customer(String customerId, String name, List<Order> orders) {
		this.customerId = customerId;
		this.name = name;
		this.orders = orders;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Order> getOrders() {
		return orders;
	}

	public void setOrders(List<Order> orders) {
		this.orders = orders;
	}

	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", name=" + name + ", orders=" + orders + "]";
	}

}

