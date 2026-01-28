package com.ds;
import java.util.Stack;
public class StackEg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<Integer> st=new Stack<>();
		
		st.add(10);
		st.push(20);
		st.push(30);
		st.push(13);
		System.out.println(st);
		st.pop();
		st.push(21);
		System.out.println(st);
		System.out.println(st.search(10));
		
	}

}
