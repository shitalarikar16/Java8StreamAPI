package com.StreamApi;

import java.util.stream.Stream;

public class StreamAPI9 {
	public static void main(String[] args) {
		Stream<String> st=Stream.of("Shital");
		st.forEach(a->System.out.println(a));
	}

}
