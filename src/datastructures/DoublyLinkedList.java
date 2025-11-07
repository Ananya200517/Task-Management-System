package datastructures;

public class DoublyLinkedList<T> {
    private class Node {
        T data;
        Node next, prev;
        Node(T d) { data = d; }
    }

    private Node head, tail;

    public void addFront(T value) {
        Node newNode = new Node(value);
        if (head == null) head = tail = newNode;
        else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    public void addBack(T value) {
        Node newNode = new Node(value);
        if (tail == null) head = tail = newNode;
        else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void printForward() {
        Node curr = head;
        while (curr != null) {
            System.out.println(curr.data);
            curr = curr.next;
        }
    }

    public void printBackward() {
        Node curr = tail;
        while (curr != null) {
            System.out.println(curr.data);
            curr = curr.prev;
        }
    }
}

