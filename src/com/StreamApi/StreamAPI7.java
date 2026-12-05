package com.StreamApi;

import java.util.stream.Stream;

public class StreamAPI7 {
	public static void main(String[] args) {

	Stream<Integer> st=Stream.of(10);
	st.forEach(s->System.out.println(s));

}
}