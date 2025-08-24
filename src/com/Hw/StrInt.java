package com.Hw;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StrInt 
{
	public static void main(String[] args) 
	{
		List<Integer> list=Arrays.asList(2,4,6,8,10);
		
		List<Integer> numbers = List.of(1,2,3,4,5,6,7,8,9,10);
		
		
	//....1 From list of integers extract even number and print them on console. 
	 list.stream().filter(s -> s%2 ==0).forEach(a -> System.out.println(a));
	 
	 
	 
	 
	 
	 System.out.println("**********************************************************************************");
	//...2 From list of integers extract even number and return them in list
	 List<Integer> evenList=list.stream().filter(s -> s%2 ==0).collect(Collectors.toList());
	 System.out.println(evenList);
	 
	 
	 
	 
	 System.out.println("**********************************************************************************");
	  //...3 count odd integers from list of integer.
     long count =list.stream().filter(s -> s%2 !=0).count();
     System.out.println(count);
     
     
     
     
     
     System.out.println("**********************************************************************************");
     //...4 Use listInteger(provided at top of doc) list to generate output as list ->> output →4,16,36,64,100.
	 List<Integer> square=list.stream()
			 .map(a -> (a*a))
			 .collect(Collectors.toList());
			 System.out.println(square);
			 
	
			 
			 
     System.out.println("**********************************************************************************");
	 //...5 Use listInteger(provided at top of doc), square every element in list and sum all of them, print sum over console.
	Optional<Integer> sum=list.stream()
			.map(a -> (a*a))
			.reduce((a,b) -> a+b);
	System.out.println(sum.get());
			
	
	
	
	
	System.out.println("**********************************************************************************");
	
	//...6  Create a integer list with duplicate and remove those with for loop and stream api.
	List<Integer> dd = list.stream()
		    .distinct()
		    .collect(Collectors.toList());
	
	System.out.println(dd);
	
	
	
	
	
	System.out.println("**********************************************************************************");
	
	//...7 . From numbers(provided at top of doc),Print all numbers greater than 5
	
	numbers.stream()
    .filter(n -> (n > 5))
    .forEach(a -> System.out.println(a));
	
	
	
	
	
	System.out.println("**********************************************************************************");
	//...8 . From numbers(provided at top of doc),find the maximum[highest] number
	
	
	
	
	
	
	
	System.out.println("**********************************************************************************");

	//....9 From numbers(provided at top of doc),find the minimum[lowest] number.

	
	
	
	
	System.out.println("**********************************************************************************");

	//..10 From numbers(provided at top of doc),count how many numbers are greater than 4.
	long count1 = numbers.stream()
            .filter(n -> n > 4)
            .count();
    System.out.println(count1);


    
    
    System.out.println("**********************************************************************************");
   
    //...11 From numbers(provided at top of doc),sort the list in reverse order.
    List<Integer> d = numbers.stream()
            .sorted(Collections.reverseOrder())
            .collect(Collectors.toList());
    System.out.println(d);
    
    
    
    
    System.out.println("**********************************************************************************");
    
    //...12 From numbers(provided at top of doc),get the first 5 elements from the list
    List<Integer> Five = numbers.stream()
            .limit(5)
            .collect(Collectors.toList());
    System.out.println(Five);
    
    
    
    
    System.out.println("**********************************************************************************");
   
    //...13 From numbers(provided at top of doc),skip the first 5 elements and store rest in list.
    List<Integer> skip = numbers.stream()
            .skip(5)
            .collect(Collectors.toList());
    System.out.println(skip); 
    
    
    
    
    System.out.println("**********************************************************************************");
    
    //...14 From numbers(provided at top of doc),check if all numbers are positive. [o/p - true/false] 
	
    boolean tf = numbers.stream()
            .allMatch(n -> n > 0);
    System.out.println(tf);
    
    
    
    
    
    System.out.println("**********************************************************************************");
    
    //...15 From numbers(provided at top of doc),check if any number is divisible by 7.[o/p - true/false]
    boolean div = numbers.stream()
            .anyMatch(n -> n % 7 == 0);
    System.out.println(d); 
    
    
    
    
    System.out.println("**********************************************************************************");
    //...16 . From numbers(provided at top of doc),convert List<Integer> to List<String>
    // Expected output: ["1", "2", ..., "10"]
    
    List<String> stringList = numbers.stream().map(String::valueOf).collect(Collectors.toList());

     System.out.println(stringList);
    
     
     System.out.println("**********************************************************************************");
    // From numbers(provided at top of doc),group numbers into even and odd using Collectors.groupingBy()
    
	}
	
	
	
	
	
	
	

	
	
}
