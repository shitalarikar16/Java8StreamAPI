package com.grouping.by.streams;

import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

import com.find.any.streams.Employee;

public class TestMainEmp {
	public static void main(String[] args) {
	ArrayList<Employee> al= new ArrayList<Employee>();
	al.add(new Employee(101,"shital",7500));
	al.add(new Employee(102,"aditi",80000));
	al.add(new Employee(103,"arya",85000));
	al.add(new Employee(104,"adi",90000));
	al.add(new Employee(102,"aditi",80000));
	al.add(new Employee(103,"arya",85000));
	al.add(new Employee(104,"adi",90000));
	System.out.println(al.stream().collect(Collectors.groupingBy(a->a.getEmpName(),Collectors.counting())));
}
}