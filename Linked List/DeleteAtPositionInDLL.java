import java.util.*;
class Node {
    int data;
    Node prev, next;

    Node(int data) {
        this.data = data;
    }
}

public class DeleteAtPositionInDLL{

    public static Node deleteAtPosition(Node head, int position) {


	if(head == null){
		System.out.println("List is empty");
		return null;        
	}

	if(position < 0){
		System.out.println("Invalid position");
		return head;
	}

	if(position == 0){
		head = head.next;

		if(head != null){
			head.prev = null;
		}
		return head;
	}
	Node temp = head;

        for (int i = 0; i < position ; i++) {

            if (temp == null) {
                System.out.println("Invalid Position");
                return head;
            }

            temp = temp.next;
        }

	if(temp == null){
		System.out.println("Invalid position");
		return head;
	}

	temp.prev.next = temp.next;

	if(temp.next != null){
		temp.next.prev = temp.prev;
	}
	return head;
	}
       
        public static void display(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.prev = head;
        head.next.next = new Node(30);
        head.next.next.prev = head.next;

        head = deleteAtPosition(head, 1);

        display(head);
    }
}
