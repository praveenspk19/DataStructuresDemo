package com.ds;
import java.util.*;
import java.util.Map.Entry;
public class HashMapEg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer,String> map=new HashMap<>();
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		for(int i=1;i<=num;i++) {
			map.put(i, sc.next());
		}
		
		for(Entry<Integer, String> m : map.entrySet()) {
			System.out.println(m.getKey()+" "+m.getValue());
			
		}
//		for(int i=0;i<=5;i++) {
//			System.out.println(map.get(sc.nextInt()));
//		}
		System.out.println(map.containsKey(5));
		
		TreeMap<Integer,Integer> tmap=new TreeMap<>();
		tmap.put(2, 10);
		tmap.put(4, 1);
		tmap.put(3, 5);
		tmap.put(1, 3);
		
		
		System.out.println(tmap);
		

	}

}
