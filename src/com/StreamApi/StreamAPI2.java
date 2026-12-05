package com.StreamApi;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Stream;

public class StreamAPI2 {
	public static void main(String[] args) {
		Set<String> set= new HashSet<String>();
		set.add("pune");
		set.add("mumbai");
		set.add("latur");
		//Stream<String> s= set.stream();
		//s.forEach(z->System.out.println(z));
		set.stream().forEach(a-> System.out.println(a));
	}

}
