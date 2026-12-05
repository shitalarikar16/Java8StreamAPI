package com.stream.collect.test;


import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamAPICollect {

	public static void main(String[] args) {
		Stream.of("pune","mumbai","latur","nilnag").filter(s->s.startsWith("p"));
		List<String> list= Stream.of("pune","mumbai","latur","nilnag").collect(Collectors.toList());
		System.out.println(list);
	}
}
