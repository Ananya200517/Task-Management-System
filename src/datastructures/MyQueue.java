package datastructures;

public class MyQueue<T> {
    private class Node {
        T data;
        Node next;
        Node(T d) { data = d; }
    }

    private Node front, rear;

    public void enqueue(T value) {
        Node newNode = new Node(value);
        if (rear == null) front = rear = newNode;
        else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public T dequeue() {
        if (front == null) throw new IllegalStateException("Queue is empty");
        T value = front.data;
        front = front.next;
        if (front == null) rear = null;
        return value;
    }

    public boolean isEmpty() {
        return front == null;
    }
}
