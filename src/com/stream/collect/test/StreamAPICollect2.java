package com.stream.collect.test;

import java.util.Set;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamAPICollect2 {
	
	public static void main(String[] args) {
		Set<String> set= Stream.of("pune","mumbai","latur").collect(Collectors.toSet());
		System.out.println(set);
	}

}
