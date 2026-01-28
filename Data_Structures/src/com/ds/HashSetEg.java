package com.ds;
import java.util.*;
public class HashSetEg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet<Integer> set=new TreeSet<>();
		set.add(1);
		set.add(23);
		set.add(5);
		set.add(21);
		set.add(18);
		set.add(12);
		set.add(3);
		set.add(23);
		System.out.println(set);
		System.out.println(set.contains(5)+" "+set.contains(2));
		
		for(Integer i:set) {
			System.out.println(i);
		}
		
		

	}

}
