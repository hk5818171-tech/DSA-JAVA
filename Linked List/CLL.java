import java.util.*;
class Node{
	int data;
	Node prev;
	Node next;
	Node(int data){
		this.data = data;
		this.prev = null;
		this.next = null;
	}
}

class CLL{
	public static void display(Node head){
		if(head == null){
			System.out.println("List is empty");
		}

	Node temp = head;

	do{
		System.out.print(temp.data + " -> ");
		temp = temp.next;
	}

	while(temp != head);

	System.out.println("back to head");
	}

	public static void main(String args[]){
	
		Node head = new Node(10);
		Node second = new Node(20);
		Node third = new Node(30);
		Node fourth = new Node(40);

		head.next = second;
		second.next = third;
		third.next = fourth;

		fourth.next = head;	

		display(head);
	}
}