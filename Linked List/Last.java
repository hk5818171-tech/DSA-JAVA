import java.util.*;

class Node{
	int data;
	Node next;

	Node(int data){
		this.data = data;
		this.next = null;
	}
}

class Last{
	Node head;

	void insertAtLast(int data){
		Node newNode = new Node(data);

		if(head == null){
			head = newNode;
			return;
		}
		
		Node temp = head;

		while(temp.next != null){
			temp = temp.next;
		}

		temp.next = newNode;
	} 

	void display(){
		Node temp = head;

		while(temp != null){
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}

	public static void main(String args[]){
		Last list = new Last();
		list.insertAtLast(50);
		list.insertAtLast(40);
		list.insertAtLast(30);

		list.display();
	
	}
}









