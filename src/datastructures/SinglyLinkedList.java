package datastructures;

public class SinglyLinkedList<T> {
    private class Node {
        T data;
        Node next;
        Node(T d) { data = d; }
    }

    private Node head;

    public void add(T value) {
        Node newNode = new Node(value);
        if (head == null) head = newNode;
        else {
            Node curr = head;
            while (curr.next != null) curr = curr.next;
            curr.next = newNode;
        }
    }

    public void printAll() {
        Node curr = head;
        while (curr != null) {
            System.out.println(curr.data);
            curr = curr.next;
        }
    }
}
