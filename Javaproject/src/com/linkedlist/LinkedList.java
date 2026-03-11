package com.linkedlist;

public class LinkedList {
		Node head;
		class Node{
			int data;
			Node next;
			
			Node(int data){
				this.data = data;
				this.next = null;
			}
		}
		
		public void insertAtEnd(int newData) {
			Node newNode = new Node(newData);
			if(head == null) {
				head = newNode;
				return;
				
			}else {
				Node last;
				last = head;
				
				while(last.next != null) {
					last = last.next; 
				}
				
				//Move the control to the last of the list after complition of a while loop
			last.next = newNode;
			}
			
		}
		public boolean searchNode(int key) {
			Node temp = head;
			while(temp != null) {
				if(temp.data == key) {
					return true;
					
				}else {
					temp = temp.next;
				}
			}
				return false;
			}
		
		public void printList() {
			Node temp = head;
			while(temp != null) {
				System.out.println(temp.data);
				temp = temp.next;
			}
		}
		public static void main(String [] args) {
			LinkedList LLnode = new LinkedList();
			boolean result = LLnode.searchNode(8);
			System.out.println(result);
			
			boolean result1 = LLnode.searchNode(10);
			System.out.println(result1);
		}}
