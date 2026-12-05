package com.streams.map;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPIEmp {
	public static void main(String[] args) {
		
	List<Employee> list= Arrays.asList(new Employee(101,"shital"),new Employee(102,"shubham"));
	List<Integer> empId= list.stream().map(e->e.id).collect(Collectors.toList());
	System.out.println(empId);

	}
}
