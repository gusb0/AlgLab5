package lab5.level2;

import lab5.level1.Student;
import java.util.LinkedList;
import java.util.Queue;

public class BinaryTreeLevel2 {
    protected class Node {
        public Student data;
        public Node left, right;
        public Node(Student data) { this.data = data; }
    }

    protected Node root;

    // Вправа ротація
    protected Node rotateRight(Node h) {
        Node x = h.left;
        h.left = x.right;
        x.right = h;
        return x;
    }

    // Ліва ротація
    protected Node rotateLeft(Node h) {
        Node x = h.right;
        h.right = x.left;
        x.left = h;
        return x;
    }

    // Публічний метод вставки
    public void insert(Student s) {
        root = insertAtRoot(root, s);
        System.out.println("Додано: " + s.getLastName());
        printLevelOrder();
    }

    // Рекурсивна вставка в корінь
    private Node insertAtRoot(Node h, Student s) {
        if (h == null) return new Node(s);
        int cmp = s.getLastName().compareTo(h.data.getLastName());
        if (cmp < 0) {
            h.left = insertAtRoot(h.left, s);
            h = rotateRight(h);
        } else if (cmp > 0) {
            h.right = insertAtRoot(h.right, s);
            h = rotateLeft(h);
        }
        return h;
    }

    public Student search(String lastName) {
        Node curr = root;
        while (curr != null) {
            int cmp = lastName.compareTo(curr.data.getLastName());
            if (cmp == 0) return curr.data;
            curr = (cmp < 0) ? curr.left : curr.right;
        }
        return null;
    }

    public void printLevelOrder() {
        if (root == null) return;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        System.out.print("Обхід у ширину: ");
        while (!queue.isEmpty()) {
            Node node = queue.poll();
            System.out.print("[" + node.data.getLastName() + "] ");
            if (node.left != null) queue.add(node.left);
            if (node.right != null) queue.add(node.right);
        }
        System.out.println("\n");
    }
}