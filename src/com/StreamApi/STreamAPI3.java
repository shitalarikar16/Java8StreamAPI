package com.StreamApi;

import java.util.Arrays;
import java.util.List;

public class STreamAPI3 {

	public static void main(String[] args) {
		List<String> list=Arrays.asList("red","pune","mumbai");
		list.stream().forEach(a->System.out.println(a));
		
		//by passing integer value
		List<Integer> list1=Arrays.asList(10,20,30,40);
		list1.stream().forEach(b->System.out.println(b));
	}

}