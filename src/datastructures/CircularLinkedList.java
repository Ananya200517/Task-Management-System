package datastructures;

public class CircularLinkedList<T> {
    private class Node {
        T data;
        Node next;
        Node(T d) { data = d; }
    }

    private Node tail;

    public void add(T value) {
        Node newNode = new Node(value);
        if (tail == null) {
            tail = newNode;
            tail.next = tail;
        } else {
            newNode.next = tail.next;
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void printAll(int cycles) {
        if (tail == null) return;
        Node curr = tail.next;
        for (int i = 0; i < cycles; i++) {
            Node start = curr;
            do {
                System.out.println(curr.data);
                curr = curr.next;
            } while (curr != start);
        }
    }
}
