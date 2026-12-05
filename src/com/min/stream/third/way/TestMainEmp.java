package com.min.stream.third.way;

import java.util.ArrayList;
import java.util.Comparator;

import com.min.stream.first.way.Employee;

public class TestMainEmp {
	
	public static void main(String[] args) {
		ArrayList<Employee> al = new ArrayList<Employee>();
		al.add(new Employee(101, "ram", 7500));
		al.add(new Employee(105, "vinit", 8500));
		al.add(new Employee(102, "akash", 8000));
		Employee emp=al.stream().min((emp1, emp2) -> {
			if (emp1.getEmpSalary() == emp2.getEmpSalary()) {
				return 0;
			} else if (emp1.getEmpSalary() > emp2.getEmpSalary()) {
				return 1;
			} else {
				return -1;
			}

		}).get();
		System.out.println(emp);
	}
	}


