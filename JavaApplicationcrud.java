package javaapplicationcrud;

import java.io.*;
import java.util.*;

public class JavaApplicationcrud {
    
    static class Student implements Serializable {
        int id;
        String name;
        int age;

        Student(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }
    }

    static List<Student> students = new ArrayList<>();
    static final String FILE_NAME = "students.dat";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadFromFile();

        while (true) {
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Number only.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {
                case 1 : addStudent();
                break;
                case 2 : viewStudents();
                break;
                case 3 : updateStudent();
                break;
                case 4 : deleteStudent();
                break;
                case 5 : {
                    System.out.println("Exit.");
                    System.exit(0);
                }
                default : System.out.println("Invalid choice!");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        if (name.isEmpty() || age <= 0) {
            System.out.println("Invalid input!");
            return;
        }

        students.add(new Student(id, name, age));
        saveToFile();
        System.out.println("Student added!");
    }

    
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        System.out.println("\n=== STUDENT LIST ===");
        for (Student s : students) {
            System.out.println("ID: " + s.id +
                               " | Name: " + s.name +
                               " | Age: " + s.age);
        }
    }

    static void updateStudent() {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.id == id) {
                System.out.print("New Name: ");
                s.name = sc.nextLine();

                System.out.print("New Age: ");
                s.age = sc.nextInt();

                saveToFile();
                System.out.println("Student updated!");
                return;
            }
        }
        System.out.println(" Student not found.");
    }

    static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        boolean removed = students.removeIf(s -> s.id == id);

        if (removed) {
            saveToFile();
            System.out.println("Student deleted!");
        } else {
            System.out.println("Student not found.");
        }
    }

    static void saveToFile() {
        try (ObjectOutputStream oos =
                 new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (ObjectInputStream ois =
                 new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            students = (List<Student>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Error loading file.");
        }
    }
 }

