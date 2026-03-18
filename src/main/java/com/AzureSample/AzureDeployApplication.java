package com.AzureSample;

import ch.qos.logback.core.net.SyslogOutputStream;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@SpringBootApplication
public class AzureDeployApplication {

	public static void main(String[] args) {
		SpringApplication.run(AzureDeployApplication.class, args);
		System.out.println("Azure Deploy Project started.");
		System.out.println();
		streamsOperations();

	}

	private static void streamsOperations() {
		List<String> names= List.of("Vinitha","Nikitha","ravi","prashanth","ravi","prashanth");
		List<Integer> numbers= List.of(1,3,5,3,7,10,11,15);
		List<String> lowercasenames  = names.stream().map(String::toLowerCase).toList();
		List<String> UPPERCASENAMES=  names.stream().map(String::toUpperCase).toList();
		System.out.println(UPPERCASENAMES);
		System.out.println(lowercasenames);
		String name="Vinitha";

		// convert string to array of chars
		List<Character> chars= name.chars().mapToObj(c->(char)c).toList();
		System.out.println(chars);
		// get the count of each chanracter
		Map<Character,Long> count =chars.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		name.chars().forEach(i->System.out.println(i));
		System.out.println(count);
		// group the strings with their lenght size
		Map<Long,List<String>> groupBySize= names.stream().collect(Collectors.groupingBy(nam-> (long) nam.length()));
		System.out.println(groupBySize);
		// Collect the names with number of their occrences
		Map<String,Long> occurencesCount=names.stream()
				.collect(Collectors.groupingBy(w->w,Collectors.counting()));
		System.out.println(occurencesCount);
		List<Character> result = name.chars()
				.mapToObj(c -> (char) c)
				.filter(ch -> name.indexOf(ch) == name.lastIndexOf(ch))
						.toList();
		System.out.println(result);
		// joing the string  streams
		String joinedString= names.stream().collect(Collectors.joining("-"));
		System.out.println(joinedString);
		System.out.println(numbers.stream().map(x->String.valueOf(x)).collect(Collectors.joining("-")));
		System.out.println(chars.stream().map(x->String.valueOf(x)).collect(Collectors.joining("-")));

Set<String> namesCopy= names.stream().collect(Collectors.mapping(Function.identity(),Collectors.toSet()));
//List<Character> charList= Arrays.asList(name.toCharArray()); wrong because asList will take only Object arrays not primitive arrays
System.out.println(namesCopy);
// find duplicates in string list
		Set<String> set= new HashSet<>();
		List<String> duplicateNames= names.stream().filter(n->!set.add(n)).toList();
		System.out.println(duplicateNames);




		//







	}

}
