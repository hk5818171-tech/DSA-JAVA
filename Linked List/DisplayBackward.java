import java.util.*;
class Node{
	int data;
	Node prev ;
	Node next ;

	Node (int data){
		this.data = data;
		this.prev = null;
		this.next = null;
	}
}

class DisplayBackward{
	public static void displayBackward(Node head){

		if(head == null){
			System.out.print("LL is empty");
			return;
		}

		Node temp = head;

		//Reach last node
		while(temp.next != null){
			temp = temp.next;
		}
		
		

		//Backward traversal

		while(temp != null){
			System.out.print(temp.data+" <-> ");
			temp = temp.prev;
		}
		System.out.print("start");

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
		displayBackward(head);
	}
}





	
		
			














		