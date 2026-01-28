package com.ds;
import java.util.*;

class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	}
}
public class LinkedListEg { // 1 -> 2-> 3/null
	Node head;
	
	void insert(int data) {
		Node newNode = new Node(data);
		if(head==null) {
			head=newNode;
			return;
		}
		
		Node temp=head;
		while(temp.next!=null) {
			temp=temp.next;
		}
		temp.next=newNode;
	}
	
	void delete(int data) {
		if(head==null)
			return;
		if(head.data==data) {
			head=head.next;
			return;
			        //temp
		}
		//  0        100      200      300    400
		// 1 /100 -> 2/300 -> 3/300 ->4/400 ->5/null
		
		
		Node temp=head;
		while(temp.next!=null && temp.next.data!=data) {
			temp=temp.next;
		}
		if(temp.next!=null) {
			temp.next=temp.next.next;
		}
		
		
	}
	
	void display() {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
		System.out.println();
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedListEg ll=new LinkedListEg();
		ll.insert(1);
		ll.insert(2);
		ll.insert(3);
		ll.insert(4);
		ll.insert(5);
		ll.display();
		ll.delete(3);
		ll.display();
		

	}

}
