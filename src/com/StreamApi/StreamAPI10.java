package com.StreamApi;

import java.util.stream.Stream;

public class StreamAPI10 {
	public static void main(String[] args) {
	
	Stream<String> st = Stream.of("pune", "mumbai", "bangalore");
	st.forEach(s -> System.out.println(s));

}

}