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

class InsertAtLast{
	public static Node insertAtLast(Node head, int data){
		Node newNode = new Node(data);

		if(head == null){
			return newNode;
		}

		Node temp = head;

		while(temp.next != null){
			temp = temp.next;
		}
		
		temp.next = newNode;
		newNode.prev = temp;

		return head;		
	}

	public static void display(Node head){
		Node temp = head;

		while(temp != null){
			System.out.print(temp.data +" <-> ");
			temp = temp.next;
		}
		System.out.println("null");

	}

	public static void main(String args[]){
		Node head = new Node(2);
		Node second = new Node(4);
		Node third = new Node(5);

		head.next = second;
		second.prev = head;

		second.next = third;
		third.prev = second;

		head = insertAtLast(head, 100); 
		display(head);
	}
}





			