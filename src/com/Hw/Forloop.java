package com.Hw;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Forloop 
{
	public static void main(String[] args) 
	{
		//...1 
		System.out.println("***1***");
		
		 List<Integer> con=new ArrayList<Integer>();
		 con.add(2);
		 con.add(4);
		 con.add(6);
		 con.add(8);
		 con.add(10);
		 
		 for(int s:con)
		 {
			 System.out.println(s);
		 }
		 

		 
		
		
		 
		 //...2
		 System.out.println("***2***");
		 
		 List<Integer> list=new ArrayList<Integer>();
		 list.add(2);
		 list.add(4);
		 list.add(6);
		 list.add(8);
		 list.add(10);
		 
		 for(int s:list)
		 {
			 System.out.print(s);
			 System.out.print(" " );
			 
		 }
		 
		 for(int i=2; i<=2; i++)
		 {
			 System.out.println(con);
		 }
		 
		  
		
		  
		  //...3 count odd integers from list of integer.
		 System.out.println("***3***");
		 
		 List<Integer> count=new ArrayList<Integer>();
		 count.add(2);
		 count.add(4);
		 count.add(6);
		 count.add(8);
		 count.add(10);
		 
		 int countOdd1 = 0;
	        for (int i = 0; i <count.size(); i++) {
	            int num = count.get(i);
	            if (num % 2 != 0) { 
	                countOdd1++;
	            }
	        }

	        System.out.println(countOdd1);
		 
		
		 
		 
		 //4
	     System.out.println("***4***");
	     
		 List<Integer> sqr=new ArrayList<Integer>();
		 sqr.add(2);
		 sqr.add(4);
		 sqr.add(6);
		 sqr.add(8);
		 sqr.add(10);
	
		 List<Integer> sqr1 = new ArrayList<>(sqr.size());
	        
	        for (int i = 0; i < sqr.size(); i++) {
	            int num = sqr.get(i);
	            sqr1.add(num * num); 
	        }
	        System.out.println(sqr1);
	
	        
	        
		 
		 //5
		 System.out.println("***5***");
		 
		  
		int sum= 0;
		for (int num : sqr) {
		    sum+= num * num;
		}
		System.out.println(sum);
		
		
		//6
		 System.out.println("***6***");
		 
		 

		 
		 
		 
		 
		 
		 
		 //7
		 System.out.println("***7***");
		 
		 
		 List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		
		for(int i=0; i<numbers.size(); i++)
		{
			int num=numbers.get(i);
			if(num > 5) {
				System.out.println(num);
			}
		}
	
		 
		
		//8
		System.out.println("***8***");
		
		int max = Integer.MIN_VALUE;
        for (int i = 0; i < numbers.size(); i++) {
            int num = numbers.get(i);
            if (num > max) {
                max = num;
            }
        }
        System.out.println(max);
        
        
        
        //9
		System.out.println("***9***");
		
		int min=Integer.lowestOneBit(10);
		for(int i=0; i<numbers.size(); i++)
		{
			int num=numbers.get(i);
			if(num < min)
			{
				min =num;
			}
		}
		System.out.println(min);
		
		
		
		
		//10
		System.out.println("***10***");
		
		int count1 = 0;
        for (int i = 0; i < numbers.size(); i++) {
            if (numbers.get(i) > 4) {
                count1++;
            }
        }
        System.out.println(count1);
		
        
        
        
        //11
        System.out.println("***11***");
        
        for(int i=numbers.size(); i>=numbers.size()-9; i-- )
        {
        	System.out.println(i);
        }
        
        
        
        //12
        System.out.println("***12***");
        
        for(int i=0; i<numbers.size(); i++)
        {
        	int num=numbers.get(i);
        	if(num<=5)
        	{
        		System.out.println(num);
        	}
        }
        
        
        
		
        System.out.println("***13***");
        //...13 From numbers(provided at top of doc),skip the first 5 elements and store rest in list
        
        for(int i=0; i<numbers.size(); i++)
        {
        	int a=numbers.get(i);
        			if(a>5) {
        			
        				System.out.println(a);}
        }
        
        
        System.out.println("***14***");
        //...14 from numbers(provided at top of doc),check if all numbers are positive. [o/p - true/false]
        boolean npositive= true;
        for(int i=0; i<numbers.size(); i++)
        {
        	if(numbers.get(i) <=0)
        	{
        		npositive =false;

        	}
        }
        System.out.println(npositive);
        
        
        
        System.out.println("***15***");
        //From numbers(provided at top of doc),check if any number is divisible by 7.[o/p - true/false]
         boolean div=true;
         
         for(int i=0; i<numbers.size(); i++)
         {
        	 int a=numbers.get(i);
        	 if(a%7 ==0)
        	 {
        		 div=false;
     		
        	 }
         }
         System.out.println(div);
        
         
         System.out.println("***16***");
         // From numbers(provided at top of doc),convert List<Integer> to List<String>
      // Expected output: ["1", "2", ..., "10"]

        List<String> ls= new ArrayList<String>();
        for(Integer s:numbers)
        {
        	ls.add(String.valueOf(s));
        }
        System.out.println(ls);
        
        
        
        System.out.println("***17***");
        //From numbers(provided at top of doc),group numbers into even and odd using Collectors.groupingBy()
//		boolean even=false;
//		boolean odd=true;
//		for(int i=0; i<=numbers.size(); i++)
//		{
//			 int a=numbers.get(i);
//			 if(a%1 ==0)
//			 {
//				 even=true;
//			 }
//			 int b=numbers.get(i);
//			 { if(b%2 ==0)
//			 
//				 odd=false;
//			 }
//			 
//			 System.out.println(even);
//			 System.out.println(odd);
//	}
//		
	}

}
