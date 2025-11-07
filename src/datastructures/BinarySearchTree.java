package datastructures;

import tasks.Task;

public class BinarySearchTree {
    private class Node {
        Task task;
        Node left, right;

        Node(Task task) {
            this.task = task;
        }
    }

    private Node root;

    public void insert(Task task) {
        root = insertRec(root, task);
    }

    private Node insertRec(Node root, Task task) {
        if (root == null) return new Node(task);
        if (task.getDueDate().compareTo(root.task.getDueDate()) < 0)
            root.left = insertRec(root.left, task);
        else
            root.right = insertRec(root.right, task);
        return root;
    }

    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.println(root.task);
            inorderRec(root.right);
        }
    }
}
