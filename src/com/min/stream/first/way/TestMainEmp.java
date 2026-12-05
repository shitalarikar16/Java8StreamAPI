package com.min.stream.first.way;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TestMainEmp {
	
	public static void main(String[] args) {
		ArrayList<Employee> al= new ArrayList<Employee>();
		al.add(new Employee(101,"shital",7500));
		al.add(new Employee(102,"shubham",85000));
		al.add(new Employee(105,"shrdha",90000));
		List<Employee> empList = al.stream().sorted((emp1, emp2) -> {
			if (emp1.getEmpSalary() == emp2.getEmpSalary()) {
				return 0;
			} else if (emp1.getEmpSalary() > emp2.getEmpSalary()) {
				return 1;
			} else {
				return -1;
			}
		}).collect(Collectors.toList());
		System.out.println(empList.get(0).getEmpSalary());
	}
		
	}


