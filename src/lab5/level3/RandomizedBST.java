package lab5.level3;

import lab5.level1.Student;
import lab5.level2.BinaryTreeLevel2;
import java.util.Random;

public class RandomizedBST extends BinaryTreeLevel2 {
    private final Random random = new Random();
    private int size = 0;

    @Override
    public void insert(Student s) {
        root = insertRandom(root, s);
        size++;
        System.out.println("Рандомізовано додано: " + s.getLastName());
        printLevelOrder();
    }

    private Node insertRandom(Node h, Student s) {
        if (h == null) return new Node(s);
        // Ймовірність 1/(N+1) стати новим коренем
        if (random.nextInt(size + 1) == 0) {
            return insertAtRootPublic(h, s);
        }
        int cmp = s.getLastName().compareTo(h.data.getLastName());
        if (cmp < 0) h.left = insertRandom(h.left, s);
        else h.right = insertRandom(h.right, s);
        return h;
    }

    // Допоміжний метод для вставки в корінь піддерева
    private Node insertAtRootPublic(Node h, Student s) {
        if (h == null) return new Node(s);
        int cmp = s.getLastName().compareTo(h.data.getLastName());
        if (cmp < 0) {
            h.left = insertAtRootPublic(h.left, s);
            h = rotateRight(h);
        } else {
            h.right = insertAtRootPublic(h.right, s);
            h = rotateLeft(h);
        }
        return h;
    }
}