package com.avg.streams;

import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.stream.Collectors;


public class TestMainEmp {
	public static void main(String[] args) {
	ArrayList<Employee> al= new ArrayList<Employee>();
	al.add(new Employee(101,"shital",7500));
	al.add(new Employee(102,"arya",7500));
	al.add(new Employee(103,"shibham",7500));
	al.add(new Employee(104,"shubh",7500));
	DoubleSummaryStatistics dss=al.stream().collect(Collectors.summarizingDouble(p->p.getEmpSalary()));
	System.out.println("AVG>>"+dss.getAverage());
	System.out.println("sum>>"+dss.getSum());
	System.out.println(dss);
	
	
	}
}
