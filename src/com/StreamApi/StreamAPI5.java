package com.StreamApi;

import java.util.stream.Stream;

public class StreamAPI5 {
	public static void main(String[] args) {
		//by using string builder 
		Stream<Object> stream=Stream.builder().add("pune").add("mumbai").add("bangalore").build();;
		stream.forEach(a->System.out.println(a));
	}

}
