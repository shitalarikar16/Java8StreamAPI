package com.streams.map;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPIMap {
	public static void main(String[] args) {
		List<String> list= Arrays.asList("shital","shitalll","arya","shubh");
		//System.out.println(list.stream().map(String::toUpperCase));
		List<String> list1=list.stream().map(String::toUpperCase).collect(Collectors.toList());
		System.out.println(list1);
		
		
	}

}
