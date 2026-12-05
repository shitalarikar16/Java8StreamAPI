package com.distinct.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.find.any.streams.Employee;

public class TestMainEmp {
	public static void main(String[] args) {
	
	    List<Employee> al = new ArrayList<Employee>();
		al.add(new Employee(101, "shital", 7500));
		al.add(new Employee(105, "aditi", 8500));
		al.add(new Employee(102, "arya", 8000));
		al.add(new Employee(102, "arya", 8000));
		al.stream().distinct().forEach(a->System.out.println(a));
		//al.stream().distinct().forEach(p -> System.out.println(p));
		
		
		
		


}

}