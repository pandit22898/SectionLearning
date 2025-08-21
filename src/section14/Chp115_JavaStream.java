package section14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;

public class Chp115_JavaStream {

	public static void main(String[] args) {
		
		steamRegular();
		streamforEachlimit();
		streamUppercase();
		streamSorted();
		streamConcat();
		streamAnymatch();
		streamCollect();
		streamDistinct();
		
		
		}
		
	public static void steamRegular() {
		
		//Count number of names starts with A in array names
		
		ArrayList<String> names = new ArrayList<String>();
		names.add("Abhijeet");
		names.add("Alekhya");
		names.add("Don");
		names.add("Rama");
		names.add("Adam");
		
		int count = 0;
		
		for(int i = 0; i<names.size(); i++)
		{
			if(names.get(i).startsWith("A"))
				
			{
			
				count++;
			}
			
			
		}
		
		System.out.println(count);

		
		long c = names.stream().filter(s->s.startsWith("A")).count();
		System.out.println(c);
		
		//Create stream with array and Count number of names1 starts with A in array names
		
		long d = Stream.of("Pramod","Sanjay","Pandit").filter(a->
				{
				a.startsWith("P");
				return false;
				}
			
				).count();
		
		System.out.println(d);
		
	
	}
	
	public static void streamforEachlimit() {
		
		// Print all the name present in ArrayList with length greater than 4
		
		ArrayList<String> names1 = new ArrayList<String>();
		names1.add("Abhijeet");
		names1.add("Alekhya");
		names1.add("Don");
		names1.add("Rama");
		names1.add("Adam");
		
		names1.stream().filter(s->s.length()>4).limit(1).forEach(s->System.out.println(s));
	}
	
	public static void streamUppercase() {
		
		Stream.of("Rahul","Rohit","Rittik").map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
	}
	
	public static void streamSorted(){
		
	List<String> ls =Arrays.asList("Abhijeet","Alekhya","Adam","Ram","Don");	
	
	ls.stream().filter(s->s.startsWith("A")).sorted().forEach(s->System.out.println(s));
	
	}

	public static void streamConcat() {
		
	List<String> list1 = Arrays.asList("Nohora","Ernesto","Bolivar");
	List<String> list2 = Arrays.asList("Esperanza","Frilehon");
	
	
	Stream<String> list3 = Stream.concat(list1.stream(), list2.stream());
	
	list3.sorted().forEach(s->System.out.println(s));
	
	
	}

	public static void streamAnymatch() {
		
		boolean flag = Stream.of("Nohora","Ernesto").anyMatch(s->s.equalsIgnoreCase("Nohora"));
		Assert.assertTrue(flag);
		
	}
	
	public static void streamCollect() {
		
		List<String> list4 = Stream.of("Abhijeet","Alekhya","Don").filter(s->s.startsWith("A"))
								.map(s->s.toUpperCase()).collect(Collectors.toList());
		
		list4.forEach(a->System.out.println(a));
		
	}

	public static void streamDistinct() {
		
		List<Integer> values = Arrays.asList(3, 2, 2, 7);
		
		List<Integer> value = values.stream().distinct().sorted().collect(Collectors.toList());
		
		System.out.println(value.get(2));
	}
	
}

