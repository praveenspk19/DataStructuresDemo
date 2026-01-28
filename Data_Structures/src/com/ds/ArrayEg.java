package com.ds;
import java.util.*;
public class ArrayEg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr = new int [10];
		for(int i=0;i<10;i++) {
			arr[i]=i;
		}
		Scanner sc=new Scanner(System.in);
		//base address= 100,
		//100,104,108,112,116......
		//i=base address+(i*4)
		//arr[104]=
		//rollno1- 50 ,rollno 2 -70
		
		System.out.print(Arrays.toString(arr));
		//Arrays.fill(arr,5);
		//System.out.print(Arrays.toString(arr));
		for(int i=0;i<10;i++) {
			arr[i]=sc.nextInt();
		//	System.out.println(arr[i]);
		}
		//tc: O(1)->retrival or access using index
		
		//10 -> 5 other 5 will wasted,
		Arrays.sort(arr);
		System.out.print(Arrays.toString(arr));
	}

}
