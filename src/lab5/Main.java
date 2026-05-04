package lab5;
import lab5.level1.Level1;
import lab5.level1.Student;
import lab5.level2.BinaryTreeLevel2;
import lab5.level3.RandomizedBST;

public class Main {
    public static void main(String[] args) {
        // --- LEVEL 1 ---
        Level1.execute();

        // --- LEVEL 2 ---
        System.out.println("\n--- РІВЕНЬ 2: BST (ВСТАВКА В КОРІНЬ) ---");
        BinaryTreeLevel2 treeL2 = new BinaryTreeLevel2();
        // Використовуємо конструктор Student з пакета level1
        treeL2.insert(new Student("Zubko", 1, "FIT", 10));
        treeL2.insert(new Student("Abeba", 2, "KNS", 20));
        treeL2.insert(new Student("Orest", 3, "FIT", 100));

        System.out.println("Пошук за ключем 'Abeba':");
        Student foundL2 = treeL2.search("Abeba");
        System.out.println(foundL2 != null ? foundL2 : "Не знайдено");

        // --- LEVEL 3 ---
        System.out.println("\n--- РІВЕНЬ 3: РАНДОМІЗОВАНЕ BST ---");
        RandomizedBST treeL3 = new RandomizedBST();
        treeL3.insert(new Student("Petrov", 1, "FIT", 50));
        treeL3.insert(new Student("Sidorov", 2, "FIT", 60));
        treeL3.insert(new Student("Ivanov", 3, "KNS", 100));

        System.out.println("Пошук за ключем 'Ivanov':");
        Student foundL3 = treeL3.search("Ivanov");
        System.out.println(foundL3 != null ? foundL3 : "Не знайдено");
    }
}