package com.StreamApi;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;


public class StreamAPI6 {

	public static void main(String[] args) throws IOException {

		//input is file means path
		Path path = Paths.get("‪C:\\Users\\HP\\OneDrive\\Desktop\\Input.txt");
		Stream<String> s = Files.lines(path);
		s.forEach(p -> System.out.println(p));
		s.close();
	}
}