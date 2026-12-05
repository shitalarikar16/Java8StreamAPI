package com.limit.streams;

import java.util.ArrayList;
import java.util.List;

public class StreamAPILimit {

	public static void main(String[] args) {
		List<String> list= new ArrayList<String>();
		list.add("shital");
		list.add("shybham");
		list.add("shubh");
		list.add("gitu");
		list.add("sweety");
		//System.out.println(list.stream().limit(2));
		list.stream().limit(2).forEach(a->System.out.println(a));
		
	}
}
