package com.min.stream.second.way;

import java.util.ArrayList;
import java.util.Comparator;

import com.min.stream.first.way.Employee;

public class TestMainEmp {

	public static void main(String[] args) {
		
		ArrayList<Employee> al= new ArrayList<Employee>();
		al.add(new Employee(101,"shital",7500));
		al.add(new Employee(102,"shubham",85000));
		al.add(new Employee(105,"shrdha",90000));
		Comparator<Employee> comp =(emp1,emp2) ->
		{
			if (emp1.getEmpSalary() == emp2.getEmpSalary()) {
				return 0;
			} else if (emp1.getEmpSalary() > emp2.getEmpSalary()) {
				return 1;
			} else {
				return -1;
			}

		};
		
		Employee emps=al.stream().min(comp).get();
		System.out.println(emps);
	}
}