package com.StreamApi;

import java.util.stream.Stream;

public class StreamAPI8 {
	public static void main(String[] args) {
		Stream<Integer> st=Stream.of(10,20,40);
		st.forEach(a->System.out.println(a));
	}

}
