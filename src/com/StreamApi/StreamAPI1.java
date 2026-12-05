package com.StreamApi;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class StreamAPI1 {
	public static void main(String[] args) {
		List<String> list=new ArrayList<String>();
		list.add("pune");
		list.add("mumbai");
		list.add("hydrab");
		
		// 1st way 
		//Stream<String> s = list.stream();
		//s.forEach(p->System.out.println(p));
		list.stream().forEach(a->System.out.println(a));
	}

}
