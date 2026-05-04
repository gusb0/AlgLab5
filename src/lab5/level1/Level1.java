package lab5.level1;

import java.util.Arrays;
import java.util.Comparator;

public class Level1 {
    public static void execute() {
        System.out.println("\n--- РІВЕНЬ 1: БІНАРНИЙ ПОШУК ---");

        // Створення масиву (мінімум 20 елементів)
        Student[] students = new Student[20];
        for (int i = 0; i < 20; i++) {
            // Унікальність за кількістю пропущених годин: 120, 115, 110...
            students[i] = new Student("Stud_" + i, (i % 4) + 1, "FIT", 120 - (i * 2));
        }
        // Гарантуємо наявність студента зі 100 годинами для завдання
        students[15] = new Student("TargetStud", 3, "KNS", 100);

        System.out.println("Початковий масив (невпорядкований):");
        printTable(students);

        // Бінарний пошук вимагає сортування за полем пошуку (missedHours)
        Arrays.sort(students, Comparator.comparingInt(Student::getMissedHours));

        System.out.println("\nМасив після сортування (для бінарного пошуку):");
        printTable(students);

        // Виконання завдання: пошук студента з 100 годинами
        int targetHours = 100;
        Student result = binarySearch(students, targetHours);

        System.out.println("\nРЕЗУЛЬТАТ ЗАВДАННЯ:");
        if (result != null) {
            System.out.println("Студент з 100 год. пропусків навчається на факультеті: "
                    + result.getFaculty() + ", Курс: " + result.getCourse());
        } else {
            System.out.println("Студента не знайдено.");
        }
    }

    private static Student binarySearch(Student[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid].getMissedHours() == target) return arr[mid];
            if (arr[mid].getMissedHours() < target) low = mid + 1;
            else high = mid - 1;
        }
        return null;
    }

    private static void printTable(Student[] arr) {
        System.out.println("---------------------------------------------------------");
        System.out.println("| Прізвище     | Курс   | Факультет  | Пропуски |");
        System.out.println("---------------------------------------------------------");
        for (Student s : arr) System.out.println(s);
        System.out.println("---------------------------------------------------------");
    }
}