import java.util.*;

class Node{
	int data;
	Node next;
	Node(int data){
		this.data = data;
		this.next = null;
	}
}

class DeleteFirst{
	public static Node deleteFirst(Node head){

		if(head == null){
			System.out.println("List is empty");
			return null;
		}

	head = head.next;
	return head;
	}

	public static void display(Node head){
		Node temp = head;
		while(temp != null){
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}
	
		System.out.println("null");
	}

	public static void main(String[] args){
		Node head = new Node(10);
		head.next = new Node(20);
		head.next.next = new Node(30);
		head.next.next.next = new Node(40);
	

		System.out.println("Before Deletion:");
		display(head);

		head = deleteFirst(head);

		System.out.println("After Deletion:");
		display(head);
	}
}