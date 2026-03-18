package com.AzureSample;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class NewClass {

    public static void main(String[] args){
        List<Character> charsList= Arrays.asList('C','H','A','R','C','H');


Map<Character, Long> countMap =
        charsList.stream()
                .collect(Collectors.groupingBy(c->c,Collectors.counting() ));

  Set<Entry<Character,Long>> entrySet= countMap.entrySet();
 List<Character>  nonRepeativeList= entrySet.stream().filter(c->c.getValue()==1).map(c->c.getKey()).toList();
 
 List<Character>  nonRepeativeList1 = charsList.stream()
		 								.collect(Collectors.groupingBy(c->c,Collectors.counting()))
		 								.entrySet()
		 								.stream()
		 								.filter(c->c.getValue()==1)
		 								.map(c->c.getKey())
		 								.toList();
 
 System.out.println(nonRepeativeList);



    }

}
