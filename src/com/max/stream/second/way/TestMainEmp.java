package com.max.stream.second.way;

import java.util.ArrayList;
import java.util.Comparator;

public class TestMainEmp {

	public static void main(String[] args) {

		ArrayList<Employee> al = new ArrayList<Employee>();
		al.add(new Employee(101, "shital", 7500));
		al.add(new Employee(105, "shubham", 8500));
		al.add(new Employee(102, "arya", 8000));
		Comparator<Employee> comp= (emp1, emp2) -> {
			if (emp1.getEmpSalary() == emp2.getEmpSalary()) {
				return 0;
			} else if (emp1.getEmpSalary() > emp2.getEmpSalary()) {
				return 1;
			} else {
				return -1;
			}

		};
		
		Employee emps=al.stream().max(comp).get();
		System.out.println(emps);
	}
}

