package com.ds.stack;

public class doubleLL {
	public void printByTail() {
		Node tail = head;
		while(tail.next != null) {
			tail = tail.next;
		}
		while(tail != null) {
			System.out.println(tail.data);
			tail = tail.prev;
		}
	}
	public static void main(String[] args) {
		doubleLL dLList = new doubleLL();
		dLList.insertAtFirst(6);
		dLList.insertAtFirst(7);
		dLList.insertAtFirst(8);
		dLList.insertAtFirst(9);
		dLList.insertAtFirst(10);
		
		System.out.println("Print from head");
		dLList.printList();
		System.out.println("print from tail");
		dLList.printByTail();
	}
}

}

