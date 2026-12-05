package com.stream.count;

import java.util.ArrayList;
import java.util.List;

public class StreamAPI5 {
	public static void main(String[] args) {
		List<String> list=new ArrayList<String>();
		list.add("ram");
		list.add("shital");
		list.add("shubham");
		list.add("shubh");
		System.out.println(list.stream().count());
	}

}
