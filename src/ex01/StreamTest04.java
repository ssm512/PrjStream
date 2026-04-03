package ex01;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Person {
	private	String	name;
	private	int		age;
	public Person (String name, int age) {
		this.name		=	name;
		this.age		=	age;
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + "]";
	}
	
} // class Person end

public class StreamTest04 {

	public static void main(String[] args) {
		
		// int[] -> IntStream : Arrays.stream(arr), int type의 Stream (명령어 사용에 제한이 있음)
		// -> Stream<Integer> : .boxed(), int -> Integer (reference type으로 변경)
		// -> List<Integer>   : .toList(), Integer 를 ArrayList로 변경
		
		// 1) int	[]	배열
		int	[]				arr		=	{1,2,3,4,5};
		
		// 2) int[] -> List<Integer>
		List<Integer>		list	=	Arrays.stream(arr)
										.boxed()
										.toList();
		System.out.println("원본 List : " + list);
		
		// 3) 전체 합계
		// mapToInt : Stream안에 있는 내용을 하나씩 꺼내서 변경 작업
		// Integer::intValue		:	Interger -> int 로 type 변경하겠다
		// Integer.valueOf(int)		:	int -> Integer type 변경 // 예시 : Integer.valueOf(30);
		int					sum		=	list.stream()
										.mapToInt( Integer::intValue )	
										.sum();
		System.out.println("합계 sum : " + sum);
		
		// 4) filter : 짝수만 추출
		List<Integer>		evenList	=	list.stream()
											.filter( n -> n%2 == 0 )
											.toList();
		System.out.println("짝수 목록 : " + evenList);
		
		// 5) map : 모든 데이터를 10배 변환
		List<Integer>		mappedList	=	list.stream()
											.map( n -> n * 10 )
											.toList();	//	stream list -> arraylist 변환
		System.out.println("배열 10배 : " + mappedList);
		
		//6) filter + map + sum
		int					result		=	list.stream()
											.filter( n -> n >= 3)
											.map ( n -> n * n )
											.mapToInt( Integer::intValue) // sum() 하려고 Integer -> int 로 변환
											.sum();		// 결과는 int
		System.out.println("최종결과 : " + result); 

		// 7) filter + map + average
		double				result2		=	list.stream()
											.filter( n -> n >= 3)
											.map ( n -> n * n )
											.mapToDouble ( Integer::doubleValue) 
											.average()			// .average() 자체가 return 하는게 Optional<Double> type 임
											.orElse(0.0);		// Optional<Double>		:	결과가 null이 될 수 없다
																//만약 null 이면 .orElse(0.0) 을 추가해서 0.0 으로 만들어 줘야 함
		System.out.println("최종결과 : " + result2); 
		
		// 8) forEach
		//Stream<String> stream = Stream.of("apple", "banana", "cherry", "durian");
		//stream.forEach(fruit -> 
		//System.out.println(fruit.toUpperCase())
		//		);

		String	[]	fruits			=	{ "cherry", "durian","apple", "banana","apple"};
		List<String>	fruitList	=	Arrays.asList(fruits);
		fruitList.stream()
				.limit(3)		//	작업대상 갯수 제한
				.distinct()		//	중복제거
				.sorted()		// 	a -> z 정렬
				.forEach(fruit -> System.out.println(fruit.toUpperCase() ) );
		
		// 9) grouping
		List<Person> people = Arrays.asList(
				new Person("John", 25),
				new Person("Jane", 30),
				new Person("Bob", 25),
				new Person("Alice", 30)
				);
		Map<Integer, List<Person>> result3 = people.stream()
				.collect(Collectors.groupingBy(Person::getAge));
				System.out.println(result3);
		
		
	} // main end

} // class StreamTest04 end
