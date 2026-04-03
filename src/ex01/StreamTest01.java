package ex01;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StreamTest01 {

	public static void main(String[] args) {
		List<String> 		list		=	Arrays.asList("banana","apple","cherry");
		Optional<String>	result		// Optional은 null
				=	list.stream() // list를 stream
				.filter(s -> s.startsWith("a") ) // 람다식을 활용한 filter, return s 인데 그 s가 "a"로 시작하는거
				.findFirst(); // 그중에서 첫번째거
		if (result.isPresent()) { // result 있냐?
			System.out.println(result.get()); // 있으면 출력 해라
		} // if end

	} // main end

} // class StreamTest01 end
