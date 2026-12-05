package com.StreamApi;

import java.util.stream.Stream;

public class StreamAPI11 {
	public static void main(String[] args) {
	
	Stream<Object> st=Stream.of(10,"shital",20,"shubham");//here we can add multiple elements in single stream
	st.forEach(a->System.out.println(a));

}

}