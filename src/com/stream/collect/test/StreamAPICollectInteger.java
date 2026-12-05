package com.stream.collect.test;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamAPICollectInteger {

	public static void main(String[] args) {

		Integer result = Stream.of(10, 20, 30).collect(Collectors.summingInt(Integer::intValue));
		System.out.println(result);
	}
}
