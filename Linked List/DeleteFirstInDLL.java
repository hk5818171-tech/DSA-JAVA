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

class DeleteFirstInDLL{

	public static Node deleteFirst(Node head){

		if( head == null){
			System.out.print("List in empty.");
			return null;
		}

		head  = head.next;

		if(head != null){
			head.prev = null;
		}
		
		return head;
	}

	public static void display(Node head){
		Node temp = head;

		while(temp != null){
			System.out.print(temp.data + " <-> ");
			temp = temp.next;
		}
		System.out.println("null");
	}

	public static void main(String args[]){
		Node head = new Node(10);
		Node second = new Node(20);
		Node third = new Node(30);
		Node fourth = new Node(40);

		head.next = second;
		second.prev = head;
		
		second.next = third;
		third.prev = second;

		third.next = fourth;
		fourth.prev = third;

		head = deleteFirst(head);
		display(head);
	}
}
		
		
	