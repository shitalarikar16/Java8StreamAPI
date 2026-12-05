package com.distinct.streams;

import java.util.ArrayList;
import java.util.List;

public class StreamAPI1 {

	public static void main(String[] args) {
		
		List<Integer> list=new ArrayList<Integer>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(50);
		list.stream().distinct().forEach(a->System.out.println(a));
	}
}
