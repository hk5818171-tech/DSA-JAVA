import java.util.*;
class Node{
	int data;
	Node prev,next;
	Node(int data){
		this.data = data;
		this.prev = null;
		this.next = null;
	}
}

class InsertFirstInDLL{

	public static Node insertFirst(Node head, int data){
		Node newNode = new Node(data);

		if(head != null){
			newNode.next = head;
			head.prev = newNode;
		}

		head = newNode;
		return head;
	}

	public static void display(Node head){
		Node temp = head;

		while(temp != null){
			System.out.print(temp.data + " <-> ");
			temp = temp.next;

		}

		System.out.print("null");

	}

	public static void main(String args[]){
		Node head = new Node(2);
		Node second = new Node(5);
		Node third = new Node(8);
		Node fourth = new Node(10);

		head.next = second;
		second.prev = head;
	
		second.next = third;
		third.prev = second;

		third.next = fourth;
		fourth.prev = third;

		head = insertFirst(head, 3);
		display(head);
	}
}



