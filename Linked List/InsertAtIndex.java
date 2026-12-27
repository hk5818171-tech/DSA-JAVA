import java.util.*;

class Node{
	int data;
	Node next;
	Node(int data){
		this.data = data;
		this.next = null;
	}
}

class InsertAtIndex{

	public static void display(Node head){
	
		Node temp = head;

		while(temp != null){
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}
	
		System.out.println("null");
	}

	public static Node insertAtIndex(Node head, int data, int index){

		Node newNode = new Node(data);

		if(index == 0){
			newNode.next = head;
			return newNode;
		}

		Node temp = head;

		for(int i =0; i<index - 1; i++){
			if(temp == null){
				System.out.println("Invalid Index");
				return head;
			}
			temp = temp.next;
		}
		
		if(temp == null){
			System.out.println("Invalid Index");
			return head;
		}

			newNode.next = temp.next;	
			temp.next = newNode;
			return head;
	}
	
	public static void main(String args[]){
		Node head = new Node(10);
		head.next = new Node(20);
		head.next.next = new Node(30);
		head.next.next.next = new Node(40);	

		System.out.println("Befor Insertion:");
		display(head);

		head = insertAtIndex(head,23,2);

		System.out.println("After Insertion:");
		display(head);
	}
}