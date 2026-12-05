package com.stream.anymatch;

import java.util.ArrayList;

public class TestMainEmpAny {
	public static void main(String[] args) {
		//write a program to fetch all records which starts with a
				ArrayList<Employee> al = new ArrayList<Employee>();
				al.add(new Employee(101, "akshay", 7500));
				al.add(new Employee(105, "chetan", 8500));
				al.add(new Employee(102, "yogesh", 8000));
				//al.stream().any
				System.out.println(al.stream().anyMatch(s->s.getEmpName().startsWith("v")));
	}

}
