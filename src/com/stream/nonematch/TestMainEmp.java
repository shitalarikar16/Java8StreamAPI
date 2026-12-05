package com.stream.nonematch;

import java.util.ArrayList;

public class TestMainEmp {

	public static void main(String[] args) {

		//write a program to fetch all records which starts with a
		ArrayList<Employee> al = new ArrayList<Employee>();
		al.add(new Employee(101, "akshay", 7500));
		al.add(new Employee(105, "abhishek", 8500));
		al.add(new Employee(102, "akash", 8000));
		//al.stream().non
		System.out.println(al.stream().noneMatch(s->s.getEmpName().startsWith("a")));
	}
}
