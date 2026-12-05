package com.stream.count;

import java.util.ArrayList;

public class TestMainEmp {

	public static void main(String[] args) {
		ArrayList<Employee> al = new ArrayList<Employee>();
		al.add(new Employee(101, "shital", 7500));
		al.add(new Employee(105, "shubham", 8500));
		al.add(new Employee(102, "shubha", 8000));
		System.out.println(al.stream().count());
	}
}
