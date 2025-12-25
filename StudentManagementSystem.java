import java.io.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }
}

abstract class Person implements Serializable {
    protected String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract void displayDetails();
}

class Student extends Person implements Serializable {
    private int id;
    private String batch;

    public Student(int id, String name, String batch) {
        super(name);
        this.id = id;
        this.batch = batch;
    }

    public int getId() {
        return id;
    }

    public String getBatch() {
        return batch;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    @Override
    public void displayDetails() {
        System.out.println("ID: " + id + ", Name: " + name + ", Batch: " + batch);
    }

    @Override
    public String toString() {
        return "Student [ID=" + id + ", Name=" + name + ", Batch=" + batch + "]";
    }
}

public class StudentManagementSystem {
    private List<Student> students;
    private final String DATA_FILE = "students.dat";

    public StudentManagementSystem() {
        students = new ArrayList<>();
        loadStudents();
    }

    public void addStudent(int id, String name, String batch) {
        try {
            for (Student s : students) {
                if (s.getId() == id) {
                    throw new IllegalArgumentException("Error: Student with ID " + id + " already exists.");
                }
            }
            students.add(new Student(id, name, batch));
            System.out.println("Student added successfully: " + name);
            saveStudents();
        } catch (Exception e) {
            System.err.println("Error adding student: " + e.getMessage());
        }
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }
        System.out.println("\n--- All Students ---");
        for (Student s : students) {
            s.displayDetails();
        }
        System.out.println("--------------------\n");
    }

    public Student searchStudent(int id) throws StudentNotFoundException {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        throw new StudentNotFoundException("Student with ID " + id + " not found.");
    }

    public void updateStudent(int id, String newName, String newBatch) {
        try {
            Student s = searchStudent(id);
            s.setName(newName);
            s.setBatch(newBatch);
            saveStudents();
            System.out.println("Student updated successfully.");
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void deleteStudent(int id) {
        try {
            boolean removed = students.removeIf(s -> s.getId() == id);
            if (removed) {
                saveStudents();
                System.out.println("Student deleted successfully.");
            } else {
                throw new StudentNotFoundException("Student with ID " + id + " not found for deletion.");
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private void saveStudents() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(students);
        } catch (Exception e) {
            System.err.println("Error saving student data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadStudents() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            Object obj = ois.readObject();
            if (obj instanceof List<?>) {
                students = (List<Student>) obj;
            }
        } catch (Exception e) {
            students = new ArrayList<>();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();

        int choice;
        do {
            System.out.println("\n--- Student Management System Menu ---");
            System.out.println("1. Add New Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student Record");
            System.out.println("5. Delete Student Record");
            System.out.println("6. Exit Application");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Student ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter Student Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Student Batch: ");
                        String batch = scanner.nextLine();
                        sms.addStudent(id, name, batch);
                        break;

                    case 2:
                        sms.displayAllStudents();
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        int sid = scanner.nextInt();
                        scanner.nextLine();
                        Student found = sms.searchStudent(sid);
                        found.displayDetails();
                        break;

                    case 4:
                        System.out.print("Enter Student ID: ");
                        int uid = scanner.nextInt();
                        scanner.nextLine();
                        Student up = sms.searchStudent(uid);
                        System.out.print("Enter new Name: ");
                        String newName = scanner.nextLine();
                        System.out.print("Enter new Batch: ");
                        String newBatch = scanner.nextLine();
                        sms.updateStudent(uid, newName, newBatch);
                        break;

                    case 5:
                        System.out.print("Enter Student ID: ");
                        int did = scanner.nextInt();
                        scanner.nextLine();
                        sms.deleteStudent(did);
                        break;

                    case 6:
                        System.out.println("Goodbye!");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
                scanner.nextLine();
            }

        } while (true);
    }
}