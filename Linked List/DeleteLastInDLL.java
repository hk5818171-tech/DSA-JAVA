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

class DeleteLastInDLL
{

	public static Node deleteLast(Node head){

		if( head == null){
			System.out.print("List in empty.");
			return null;
		}

		if(head.next == null){
			return null;
		}
		
		Node temp = head;

		while (temp.next != null){
			temp = temp.next;
	}
	temp.prev.next = null;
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

		head = deleteLast(head);
		display(head);
	}
}
		
		
	