import java.io.*;
import java.util.Scanner;

public class Student extends User{
    private final String STUDENT_MARKS_FILE;
    private final String STUDENT_DETAILS_FILE;
    private final String TEACHER_DETAILS_FILE;
    private final String CLASSES_FILE;

    public Student(String studentCredentialsFile, String studentMarksFile, String studentDetailsFile, String teacherDetailsFile, String classesFile) {
        super(studentCredentialsFile);
        this.STUDENT_MARKS_FILE = studentMarksFile;
        this.STUDENT_DETAILS_FILE = studentDetailsFile;
        this.TEACHER_DETAILS_FILE = teacherDetailsFile;
        this.CLASSES_FILE = classesFile;
    }

    public void displayAssignedTeacher(Scanner scanner) {
        System.out.print("Enter your username: ");
        String username = scanner.nextLine();
        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        if (authenticate(username, password)) {
            System.out.print("Enter your class name: ");
            String className = scanner.nextLine();

            try (BufferedReader reader = new BufferedReader(new FileReader(CLASSES_FILE))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length == 2 && parts[0].equals(className)) {
                        String teacherName = parts[1];
                        System.out.println("Teacher assigned to class " + className + ": " + teacherName);
                        return;
                    }
                }
                System.out.println("No teacher assigned to class " + className);
            } catch (IOException e) {
                System.err.println("Error reading class assignments file: " + e.getMessage());
            }
        } else {
            System.out.println("Authentication failed. Unable to display class assignments.");
        }
    }
    public void studentLogin(Scanner scanner) {
        System.out.print("Enter student username: ");
        String username = scanner.nextLine();
        System.out.print("Enter student password: ");
        String password = scanner.nextLine();

        if (authenticate(username, password)) {
            System.out.println("Login successful!");

            // Assuming the student ID is the username
            String studentId = username;
            displayStudentMarks(studentId);
        } else {
            System.out.println("Invalid username or password. Please try again.");
        }
    }

    public void addStudentDetails(Scanner scanner) {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (authenticate(username, password)) {
            try (FileWriter writer = new FileWriter(STUDENT_DETAILS_FILE, true);
                 BufferedWriter bufferedWriter = new BufferedWriter(writer)) {
                System.out.print("Enter your age: ");
                String age = scanner.nextLine();
                System.out.print("Enter your name: ");
                String name = scanner.nextLine();
                System.out.print("Enter your phone number: ");
                String phoneNumber = scanner.nextLine();
                System.out.print("Enter your mother's name: ");
                String motherName = scanner.nextLine();

                bufferedWriter.write(name + "," + age + "," + phoneNumber + "," + motherName + "\n");
                System.out.println("Details added successfully!");
            } catch (IOException e) {
                System.err.println("Error writing to file: " + e.getMessage());
            }
        } else {
            System.out.println("Authentication failed. Please try again.");
        }
    }

    private void displayStudentMarks(String studentId) {
        try (BufferedReader reader = new BufferedReader(new FileReader(STUDENT_MARKS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length >= 4 && parts[0].equals(studentId)) {
                    System.out.println("Student ID: " + studentId);
                    System.out.println("COMBINE MATHS: " + parts[1]);
                    System.out.println("PHYSICS: " + parts[2]);
                    System.out.println("CHEMISTRY: " + parts[3]);
                    return;
                }
            }
            System.out.println("No marks found for student ID: " + studentId);
        } catch (IOException e) {
            System.err.println("Error reading student marks file: " + e.getMessage());
        }
    }
    public void displayTeacherDetails(Scanner scanner) {
        System.out.print("Enter your username: ");
        String username = scanner.nextLine();
        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        if (authenticate(username, password)) {
            try (BufferedReader reader = new BufferedReader(new FileReader(TEACHER_DETAILS_FILE))) {
                System.out.print("Enter teacher name: ");
                String teacherName = scanner.nextLine();
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length == 3 && parts[0].equals(teacherName)) {
                        System.out.println("Teacher Name: " + parts[0]);
                        System.out.println("Age: " + parts[1]);
                        System.out.println("Phone Number: " + parts[2]);
                        return;
                    }
                }
                System.out.println("Teacher details not found for name: " + teacherName);
            } catch (IOException e) {
                System.err.println("Error reading teacher details file: " + e.getMessage());
            }
        } else {
            System.out.println("Authentication failed. Unable to display teacher details.");
        }
    }


}
