package com.stream.collect.test;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamAPICollectCount {

	public static void main(String[] args) {
		long l= Stream.of("pune","mumbai","latur").collect(Collectors.counting());
		System.out.println(l);
	}
}
