package ClassAndObject.Lab2;

import java.util.Scanner;

public class Test {
    static Scanner sc = new Scanner(System.in);
    static Student[] students = new Student[100];
    static int count = 0;

    public static boolean isDuplicateId(String id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equalsIgnoreCase(id)) {
                return true;
            }
        }
        return false;
    }

    public static int findStudentIndex(String id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }

    public static String inputId() {
        String id;

        while (true) {
            System.out.print("Enter ID: ");
            id = sc.nextLine();

            if (!isDuplicateId(id)) {
                return id;
            }
            System.out.println("ID already exists!");
        }
    }

    public static String inputName() {
        String name;

        while (true) {
            System.out.print("Enter Name: ");
            name = sc.nextLine();

            if (!name.trim().isEmpty()) {
                return name;
            }
            System.out.println("Name cannot be empty!");
        }
    }

    public static int inputAge() {
        int age;

        while (true) {
            try {
                System.out.print("Enter Age: ");
                age = Integer.parseInt(sc.nextLine());

                if (age >= 18) {
                    return age;
                }
                System.out.println("Age must be >= 18!");

            } catch (NumberFormatException e) {
                System.out.println("Invalid age!");
            }
        }
    }

    public static String inputGender() {
        String gender;

        while (true) {
            System.out.print("Enter Gender (male/female): ");
            gender = sc.nextLine().toLowerCase();

            if (gender.equals("male") || gender.equals("female")) {
                return gender;
            }

            System.out.println("Gender must be male or female!");
        }
    }

    public static String inputAddress() {
        System.out.print("Enter Address: ");
        return sc.nextLine();
    }

    public static String inputEmail() {
        System.out.print("Enter Email: ");
        return sc.nextLine();
    }


    // Create student
    public static void createStudent() {
        if (count >= 100) {
            System.out.println("Student is full");
            return;
        }

        String id = inputId();
        String name = inputName();
        int age = inputAge();
        String address = inputAddress();
        String gender = inputGender();
        String email = inputEmail();

        students[count] = new Student(id, name, age, address, gender, email);
        count++;

        System.out.println("Create successfully!");
    }

    // Display all
    public static void displayAll() {
        if (count == 0) {
            System.out.println("No students found!");
            return;
        }
        for (int i = 0; i < count; i++) {
            students[i].display();
        }
    }

    // Find by ID
    public static void findById() {
        System.out.println("Enter ID:");
        String id = sc.nextLine();

        int index = findStudentIndex(id);

        if (index == -1) {
            System.out.println("Student not found!");
        } else {
            students[index].display();
        }
    }

    // Update student
    public static void updateStudent() {
        System.out.println("Enter ID:");
        String id = sc.nextLine();
        String name = inputName();
        int age = inputAge();
        String address = inputAddress();
        String email = inputEmail();
        String gender = inputGender();

        int index = findStudentIndex(id);

        if (index == -1) {
            System.out.println("Student not found!");
            return;
        }

        students[index].setName(name);
        students[index].setAge(age);
        students[index].setAddress(address);
        students[index].setGender(gender);
        students[index].setEmail(email);

        System.out.println("Update successfully!");
    }

    // Main method
    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Create a student");
            System.out.println("2. Display all");
            System.out.println("3. Find a student by id");
            System.out.println("4. Update a student by id");
            System.out.println("5. Quit");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    createStudent();
                    break;
                case 2:
                    displayAll();
                    break;
                case 3:
                    findById();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    System.out.println("Program exited!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}