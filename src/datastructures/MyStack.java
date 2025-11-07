package datastructures;

public class MyStack<T> {
    private class Node {
        T data;
        Node next;
        Node(T d) { data = d; }
    }

    private Node top;

    public void push(T value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    public T pop() {
        if (top == null) throw new IllegalStateException("Stack is empty");
        T value = top.data;
        top = top.next;
        return value;
    }

    public T peek() {
        if (top == null) throw new IllegalStateException("Stack is empty");
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }
}
