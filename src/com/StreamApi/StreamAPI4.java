package com.StreamApi;

import java.util.Arrays;
import java.util.stream.Stream;

public class StreamAPI4 {

	public static void main(String[] args) {
		String[] a = { "shital", "vishal", "suresh" }; // input is array means a
		Stream<String> s1 = Arrays.stream(a);
		s1.forEach(s -> System.out.println(s));
		
		
	}
}
