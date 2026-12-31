import java.util.*;
class Node{
	int data;
	Node pre;	
	Node next;
	Node(int data){
		this.data = data;
		this.pre = null;
		this.next = null;
	}
}

class CLL2{
	public static void display(Node head){
		if(head == null){
			System.out.print("List is empty");
			return ;
		}

		Node temp = head;

		do{
			System.out.print(temp.data+" <-> ");
			temp = temp.next;
			}while(temp != head);

		System.out.println("back to head");
		}

		public static void main(String args[]){
			Node head = new Node(20);
			Node second = new Node(30);
			Node third = new Node(40);
			Node fourth = new Node(50);

			head.next = second;
			second.pre = head;

			second.next = third;
			third.pre = second;

			third.next = fourth;
			fourth.pre = third;

			fourth.next = head;
			head.pre = fourth;

			display(head);
	}
}










