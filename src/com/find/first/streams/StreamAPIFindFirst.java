package com.find.first.streams;

import java.util.OptionalInt;
import java.util.stream.IntStream;

public class StreamAPIFindFirst {
	public static void main(String[] args) {
		IntStream stream = IntStream .of(4,5,8,10,12,15,16).parallel();
		stream=stream.filter(i->i%4==0);
		OptionalInt op=stream.findAny();
		if(op.isPresent())
		{
			System.out.println(op.getAsInt());
		}
	}

}
