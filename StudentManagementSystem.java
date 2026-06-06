import java.util.*;
import java.io.*;

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {

        loadData();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Remove Student");
            System.out.println("6. Save Data");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    removeStudent();
                    break;

                case 6:
                    saveData();
                    break;

                case 7:
                    saveData();
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

    }

    // ---------------- ADD STUDENT ----------------
    static void addStudent() {

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        // Check duplicate roll number
        for (Student s : students) {
            if (s.rollNo == rollNo) {
                System.out.println("Roll number already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter Grade: ");
        String grade = sc.nextLine();

        students.add(new Student(rollNo, name, grade));

        System.out.println("Student added successfully!");
    }

    // ---------------- DISPLAY ----------------
    static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.println("\n===== STUDENT LIST =====");

        for (Student s : students) {
            s.display();
        }

        System.out.println("----------------------");
        System.out.println("Total Students: " + students.size());
    }

    // ---------------- SEARCH ----------------
    static void searchStudent() {

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();

        for (Student s : students) {
            if (s.rollNo == rollNo) {
                System.out.println("Student Found:");
                s.display();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // ---------------- UPDATE ----------------
    static void updateStudent() {

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {

            if (s.rollNo == rollNo) {

                System.out.print("Enter new name: ");
                String name = sc.nextLine();

                System.out.print("Enter new grade: ");
                String grade = sc.nextLine();

                if (!name.trim().isEmpty()) {
                    s.name = name;
                }

                if (!grade.trim().isEmpty()) {
                    s.grade = grade;
                }

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // ---------------- REMOVE ----------------
    static void removeStudent() {

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).rollNo == rollNo) {

                students.remove(i);
                System.out.println("Student removed successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // ---------------- SAVE DATA ----------------
    static void saveData() {

        try {
            FileWriter fw = new FileWriter(FILE_NAME);

            for (Student s : students) {
                fw.write(s.toFileString() + "\n");
            }

            fw.close();

            System.out.println("Data saved successfully!");

        } catch (Exception e) {
            System.out.println("Error saving data!");
        }
    }

    // ---------------- LOAD DATA ----------------
    static void loadData() {

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) return;

            Scanner fileReader = new Scanner(file);

            while (fileReader.hasNextLine()) {

                String line = fileReader.nextLine();
                String[] data = line.split(",");

                int rollNo = Integer.parseInt(data[0]);
                String name = data[1];
                String grade = data[2];

                students.add(new Student(rollNo, name, grade));
            }

            fileReader.close();

        } catch (Exception e) {
            System.out.println("Error loading data!");
        }
    }
}