package ex01;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamTest02 {

	public static void main(String[] args) {
		
		List<String>		list		=	Arrays.asList("apple", "banana", "cherry");
		List<String>		result		
					=	list.stream()
					.filter( s -> s.contains("a"))	// "a"가 포함된걸 뽑아라
					.collect(Collectors.toList()); // 뽑은걸 모아라 
		System.out.println(result);
		
	} // main end
	
} // class StreamTest02 end
