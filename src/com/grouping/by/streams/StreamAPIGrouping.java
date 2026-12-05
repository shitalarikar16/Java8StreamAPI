package com.grouping.by.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class StreamAPIGrouping {

	public static void main(String[] args) {
		List<String> list= new ArrayList<String>();
		list.add("shital");
		list.add("aditti");
		list.add("arya");
		list.add("sandip");
		list.add("shital");
		list.add("aditti");
		System.out.println(list.stream().collect(Collectors.groupingBy(a->a,Collectors.counting())));
	}
}
