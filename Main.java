import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        // Add 10 student objects
        students.add(new Student(10, "Alice", "123 Main St"));
        students.add(new Student(3, "Bob", "456 Oak St"));
        students.add(new Student(7, "Charlie", "789 Pine St"));
        students.add(new Student(1, "David", "321 Maple St"));
        students.add(new Student(9, "Eve", "654 Cedar St"));
        students.add(new Student(2, "Frank", "987 Birch St"));
        students.add(new Student(8, "Grace", "147 Elm St"));
        students.add(new Student(5, "Hannah", "258 Spruce St"));
        students.add(new Student(6, "Ian", "369 Walnut St"));
        students.add(new Student(4, "Jack", "741 Ash St"));

        System.out.println("Original List:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Sort by name
        SelectionSort.sort(students, new SortByName());
        System.out.println("\nSorted by Name:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Sort by roll number
        SelectionSort.sort(students, new SortByRollNo());
        System.out.println("\nSorted by Roll No:");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}


