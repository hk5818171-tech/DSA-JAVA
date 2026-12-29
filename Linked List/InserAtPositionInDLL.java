import java.util.*;
class Node {
    int data;
    Node prev, next;

    Node(int data) {
        this.data = data;
    }
}

public class InserAtPositionInDLL{

    public static Node insertAtPosition(Node head, int data, int position) {

        if (position < 0) {
            System.out.println("Invalid Position");
            return head;
        }

        if (position == 0) {
            Node newNode = new Node(data);

            newNode.next = head;

            if (head != null) {
                head.prev = newNode;
            }

            return newNode;
        }

        Node temp = head;

        for (int i = 0; i < position - 1; i++) {

            if (temp == null) {
                System.out.println("Invalid Position");
                return head;
            }

            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid Position");
            return head;
        }

        Node newNode = new Node(data);

        newNode.next = temp.next;
        newNode.prev = temp;

        if (temp.next != null) {
            temp.next.prev = newNode;
        }

        temp.next = newNode;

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

        head = insertAtPosition(head, 25, 2);

        display(head);
    }
}
