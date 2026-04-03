package ex01;

import java.util.Arrays;
import java.util.List;

public class StreamTest03 {

	public static void main(String[] args) {
		
		//Integer	[]		arr			=	{1,2,3,4,5};
		List<Integer>	numbers		=	Arrays.asList(1,2,3,4,5);
		System.out.println(numbers);	//	배열임	[1, 2, 3, 4, 5]
		int				sum			
				=	numbers.stream()
					.reduce(0, Integer::sum);	// 정적(static) 매서드 호출	
					// 5 + -> numbers에서 5를 꺼내고, 다음 4를 꺼내서 더함. 마지막에는 배열에 요소가 다 꺼내어짐 (.reduce), 일종의 pop 된다고 보면 됨 
					// .reduce 뒤에는 뭐 다른 걸 하라고 시키지 못함
					// .reduce나 .filter를 사용하려면 stream type 이어야 함
					// Integer::sum
					// Integer.sum
					// Integer 클래스의 정적 매서드 sum(int a, int b) : Integer.sum(int a, int b)
					// 람다식 : (a,b) -> a + b
					/// 
		System.out.println(sum);
		
		List<Integer> list = Arrays.asList(3, 2, 3, 4, 5);
		int sum2 = list.stream().reduce(0, (a, b) -> a + b);		
		System.out.println(sum2);
		

	} // main end

} // class StreamTest03 end
