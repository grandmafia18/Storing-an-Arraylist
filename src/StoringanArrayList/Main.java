package StoringanArrayList;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        
        // Add 10 sample students
        students.add(new Student(101, "Alice", "123 Main St"));
        students.add(new Student(105, "Bob", "456 Oak Ave"));
        students.add(new Student(103, "Charlie", "789 Pine Rd"));
        students.add(new Student(102, "Diana", "321 Elm St"));
        students.add(new Student(107, "Eve", "654 Birch Ln"));
        students.add(new Student(104, "Frank", "987 Cedar Dr"));
        students.add(new Student(106, "Grace", "147 Maple Blvd"));
        students.add(new Student(109, "Henry", "258 Willow Ct"));
        students.add(new Student(108, "Ivy", "369 Aspen Way"));
        students.add(new Student(110, "Jack", "741 Spruce Pl"));

        System.out.println("Original list:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Sort by name using custom selection sort
        SelectionSort.selectionSort(students, new NameComparator());
        System.out.println("\nSorted by name:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Sort by rollno using custom selection sort (resort the same list)
        SelectionSort.selectionSort(students, new RollNoComparator());
        System.out.println("\nSorted by rollno:");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}