package com.stream.allmatch;

import java.util.ArrayList;

public class TestMainAll {

	public static void main(String[] args) {

		//write a program to fetch all records which starts with a
		ArrayList<Employee> al = new ArrayList<Employee>();
		al.add(new Employee(101, "shital", 7500));
		al.add(new Employee(105, "shubham", 8500));
		al.add(new Employee(102, "shibattt", 8000));
		System.out.println(al.stream().allMatch(s->s.getEmpName().startsWith("a")));
	}
}
