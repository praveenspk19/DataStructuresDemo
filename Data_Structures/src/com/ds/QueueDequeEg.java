package com.ds;

import java.util.*;
public class QueueDequeEg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue<Integer> q=new LinkedList<>();
		q.add(15);
		q.add(20);
		q.add(18);
		q.offer(21);
		System.out.println(q);
		q.poll();
		System.out.println(q);
		q.offer(25);
		System.out.println(q);
		System.out.println(q.peek());
		System.out.println(q.isEmpty());
		
		
		Deque <Integer> dq= new ArrayDeque<>();
		
		dq.add(15);
		dq.add(20);
		dq.add(18);
		dq.offer(21);
		dq.addFirst(10);
		dq.addLast(30);
		System.out.println(dq);
		System.out.println(dq.peekFirst());
		System.out.println(dq.peekLast());
		System.out.println(dq.pollFirst()+" "+dq);
		System.out.println(dq.pollLast()+" "+dq);
		
		
		
		

	}

}
