import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class NonAcademicStaff extends User {
    private final String TEACHER_DETAILS_FILE;
    private final String CLASSES_FILE;

    public NonAcademicStaff(String nonAcademicStaffCredentialsFile, String teacherDetailsFile, String classesFile) {
        super(nonAcademicStaffCredentialsFile);
        this.TEACHER_DETAILS_FILE = teacherDetailsFile;
        this.CLASSES_FILE = classesFile;
    }

    public boolean signIn(Scanner scanner) {
        System.out.print("Enter non-academic staff username: ");
        String username = scanner.nextLine();
        System.out.print("Enter non-academic staff password: ");
        String password = scanner.nextLine();

        return authenticate(username, password);
    }

    public void addTeacherDetails(Scanner scanner) {
        try (FileWriter writer = new FileWriter(TEACHER_DETAILS_FILE, true);
             BufferedWriter bufferedWriter = new BufferedWriter(writer)) {
            System.out.print("Enter teacher name: ");
            String name = scanner.nextLine();
            System.out.print("Enter teacher age: ");
            String age = scanner.nextLine();
            System.out.print("Enter teacher phone number: ");
            String phoneNumber = scanner.nextLine();

            bufferedWriter.write(name + "," + age + "," + phoneNumber + "\n");
            System.out.println("Teacher details added successfully!");
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

    public void assignTeacherToClass(Scanner scanner) {
        try (FileWriter writer = new FileWriter(CLASSES_FILE, true);
             BufferedWriter bufferedWriter = new BufferedWriter(writer)) {
            System.out.print("Enter teacher name: ");
            String teacherName = scanner.nextLine();
            System.out.print("Enter class name: ");
            String className = scanner.nextLine();

            bufferedWriter.write(className + "," + teacherName + "\n");
            System.out.println("Teacher assigned to class successfully!");
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
}