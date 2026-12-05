package com.limit.streams;

import java.util.ArrayList;
import java.util.List;

public class StringAPILimits {
	
	public static void main(String[] args) {
		List<String> list= new ArrayList<String>();
		list.add("shital");
		list.add("shubham");
		list.add("sandip");
		list.add("manisha");
		//System.out.println(list.stream().limit(2));
		list.stream().limit(3).forEach(a->System.out.println(a));
		
	}

}
