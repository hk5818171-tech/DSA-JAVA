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

class DisplayDLL{
	
	public static void display(Node head){

		Node temp = head;

		while(temp != null){
			if(temp.prev == null){
				System.out.print("null <-> ");
			}

			System.out.print(temp.data + " <-> ");
				temp = temp.next;
		}
			System.out.print("null");
	}

	public static void main(String args[]){

		Node head = new Node(20);
		Node second = new Node(30);
		Node third = new Node(40);
		Node fourth = new Node(50);
	
		head.next = second;
		second.prev = head;

		second.next = third;
		third.prev = second;

		third.next = fourth;
		fourth.prev = third;

		display(head);
	}
}	





			