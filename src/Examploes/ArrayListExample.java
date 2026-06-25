package Examploes;

import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<String> students = new ArrayList<>();

        // Add elements
        students.add("Nabaraj");
        students.add("Ram");
        students.add("Sita");
        students.add("Hari");

        // Display all elements
        System.out.println("Student List:");
        for (String student : students) {
            System.out.println(student);
        }

        // Get element by index
        System.out.println("\nStudent at index 1: " + students.get(1));

        // Update element
        students.set(2, "Gita");
        System.out.println("\nAfter Updating:");
        System.out.println(students);

        // Remove element
        students.remove("Hari");
        System.out.println("\nAfter Removing Hari:");
        System.out.println(students);

        // Size of ArrayList
        System.out.println("\nTotal Students: " + students.size());

        // Check element exists
        if (students.contains("Ram")) {
            System.out.println("Ram is in the list.");
        }

        // Clear ArrayList
        students.clear();
        System.out.println("\nAfter Clear:");
        System.out.println(students);
    }
}