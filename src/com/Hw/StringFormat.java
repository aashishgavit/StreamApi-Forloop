package com.Hw;
     
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StringFormat 
{
	public static void main(String[] args) 
	{
		List<String> words=Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple", "mango"); 
		
		//...1 Print all Words.
		
		for(String f:words)
		{
			System.out.println(f);
		}
		
		words.stream().forEach(a -> System.out.println(a));
		
		
		
		System.out.println("***2***");
		//...2 Print all words that start with 'a'
		
		for(String f:words)
		{
			if(f.startsWith("a"))
			{
				System.out.println(f);
			}
		}
		
		
		words.stream().filter(l -> l.startsWith("a")).forEach(a -> System.out.println(a));
		
		
		System.out.println("***3***");
		//...3 Print all words with length greater than 5.
		
		for(String grt:words)
		{
			if(grt.length() >5)
			{
				System.out.println(grt);
			}
		}

		words.stream().filter(a -> a.length() > 5).forEach(s -> System.out.println(s));
		
		
		System.out.println("***4***");
		//...4 Convert all strings to uppercase and store it in list.
	    
		List<String> upcase=new ArrayList<String>();
		for(String up:words)
		{
			upcase.add(up.toUpperCase());
		}
		System.out.println(upcase);
		
	List<String>	upcases= words.stream().map(a -> a.toUpperCase()).collect(Collectors.toList());
	System.out.println(upcases);
	
	
	
	System.out.println("***5***");
	//...5  Convert all strings to lowercase and store it in list.
	
	List<String> lowcase=new ArrayList<String>();
	
	for(String lc:words)
	{
		lowcase.add(lc.toLowerCase());
	}
	System.out.println(lowcase);
	
	
	List<String> lowercase= words.stream().map(s -> s.toLowerCase()).collect(Collectors.toList());
	System.out.println(lowercase);
	
	System.out.println("***6***");
	//...6 Remove duplicates from the list
	
	for(String rm : words)
	{
		
	}
	
	words.stream().distinct().forEach(s -> System.out.println(s));

	
	
	System.out.println("***7***");
	//...7 Sort the list alphabetically.

	Collections.sort(words);
	System.out.println(words);

	words.stream().sorted().forEach(a -> System.out.println(a));
	
	
	
	
	System.out.println("***8***");
	//...8 Sort the list in reverse alphabetical order
	
    Collections.sort(words, Collections.reverseOrder());
    for(String rvs : words)
    {
    	System.out.println(rvs);
    }
    
    List<String> re = words.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
	System.out.println(re);
	
	
	System.out.println("***9***");
	//...9 Count how many times "apple" appears
	
	
	int count=0;
	for(String cc:words)
	{
		if(cc.contains("apple"))
		{
			count++;
			
		}
	}
	System.out.println(count);
	
	long counts=words.stream().filter(k -> k.contains("apple")).count();
	System.out.println(counts);
	
	
	
	System.out.println("***10***");
	//...10 Count words with length exactly 5
	
	for(String leg:words)
	{
		if(leg.length() ==5)
		{
			counts++;
		}
	}
	System.out.println(counts);
	
	
	long co=words.stream().filter(k -> k.equals("grape") || k.equals("orange")).count();
	System.out.println(co);
	
	
	System.out.println("***11***");
	//...11 Find the longest word
	
	String longest=" ";
	for(String lon:words)
	{
		if(lon.length() > longest.length())
		{
			longest=lon;
		}
	}
	System.out.println(longest);
	
	Optional<String> longestOpt = words.stream()
		    .max(Comparator.comparingInt(String::length));

		longestOpt.ifPresent(word -> System.out.println( word));
	

		System.out.println("***12***");
		//...12 Find the shortest word
		
		String shortest=words.get(0);
		for(String st:words)
		{
			if(st.length() < shortest.length())
			{
				shortest=st;
			}
		}
	System.out.println(shortest);
	
	Optional<String> sht=words.stream().min(Comparator.comparingInt(String::length));
	sht.ifPresent(w -> System.out.println(w));
	
	
	
	
	System.out.println("***13***");
	//...13 Join all words into a single string separated by commas
	

	StringBuilder sb = new StringBuilder();
	for(int i=0; i<words.size(); i++)
	{
		sb.append(words.get(i));
		if(i < words.size()-1) 
		{
			sb.append(",");
		}
	}
	
	String result = sb.toString();
	System.out.println(result);
	
	String res=words.stream().collect(Collectors.joining(","));
	System.out.println(res);
	
	
	
	
	
	
	
	
	
	
	
	
	
	}

}
