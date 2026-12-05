package com.limit.streams;

import java.util.ArrayList;

public class TestMainEmp {

	public static void main(String[] args) {
		ArrayList<Employee> al= new ArrayList<Employee>();
		al.add(new Employee(101,"Ram",75000));
		al.add(new Employee(102,"shital",86000));
		al.add(new Employee(105,"sandip",400000));
		al.stream().limit(2).forEach(a->System.out.println(a));
	}
}
