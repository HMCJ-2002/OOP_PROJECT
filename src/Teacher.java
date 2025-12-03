import java.io.*;
import java.util.Scanner;

public class Teacher extends User {
    private final String STUDENT_MARKS_FILE;
    private final String STUDENT_DETAILS_FILE;
    private final String CLASSES_FILE;


    public Teacher(String teacherCredentialsFile, String studentMarksFile, String studentDetailsFile,String classesFile) {
        super(teacherCredentialsFile);
        this.STUDENT_MARKS_FILE = studentMarksFile;
        this.STUDENT_DETAILS_FILE = studentDetailsFile;
        this.CLASSES_FILE = classesFile;
    }

    public boolean signIn(Scanner scanner) {
        System.out.print("Enter teacher username: ");
        String username = scanner.nextLine();
        System.out.print("Enter teacher password: ");
        String password = scanner.nextLine();

        return authenticate(username, password);
    }
    public void displayAssignedClassForTeacher(String teacherName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(CLASSES_FILE))) {
            String line;
            boolean found = false;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2 && parts[1].equals(teacherName)) {
                    found = true;
                    String className = parts[0];
                    System.out.println("Teacher " + teacherName + " is assigned to class: " + className);
                }
            }
            if (!found) {
                System.out.println("No class assigned for teacher: " + teacherName);
            }
        } catch (IOException e) {
            System.err.println("Error reading class assignments file: " + e.getMessage());
        }
    }
    public void displayAssignedTeacherForClass(Scanner scanner) {
        System.out.print("Enter class name: ");
        String className = scanner.nextLine();

        try (BufferedReader reader = new BufferedReader(new FileReader(CLASSES_FILE))) {
            String line;
            boolean found = false;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2 && parts[0].equals(className)) {
                    found = true;
                    String teacherName = parts[1];
                    System.out.println("Teacher assigned to class " + className + ": " + teacherName);
                    break;
                }
            }
            if (!found) {
                System.out.println("No teacher assigned to class " + className);
            }
        } catch (IOException e) {
            System.err.println("Error reading class assignments file: " + e.getMessage());
        }
    }
    public void updateStudentMarks(Scanner scanner) {
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine();

        boolean studentExists = false;
        String[] marks = new String[3];
        try (BufferedReader br = new BufferedReader(new FileReader(STUDENT_MARKS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(studentId)) {
                    studentExists = true;
                    for (int i = 0; i < 3; i++) {
                        marks[i] = parts[i + 1]; // Store existing marks
                    }
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

        try (FileWriter writer = new FileWriter(STUDENT_MARKS_FILE, true);
             BufferedWriter bufferedWriter = new BufferedWriter(writer)) {
            if (studentExists) {
                // Overwrite existing marks
                bufferedWriter.write(studentId);
                for (String mark : marks) {
                    bufferedWriter.write("," + mark);
                }
            } else {
                // Append marks for a new student
                bufferedWriter.write(studentId);
                for (int i = 1; i <= 3; i++) {
                    System.out.print("Enter marks for Subject (1=COMBINE MATHS/2=PHYSICS/3=CHEMISTRY)   " + i + ": ");
                    int mark = scanner.nextInt();
                    bufferedWriter.write("," + mark);
                }
            }
            bufferedWriter.newLine();
            System.out.println("Marks added successfully!");
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

    public void checkStudentDetails(Scanner scanner) {
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine();

        try (BufferedReader reader = new BufferedReader(new FileReader(STUDENT_DETAILS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4 && parts[0].equals(studentId)) {
                    System.out.println("Student ID: " + studentId);
                    System.out.println("Name: " + parts[0]);
                    System.out.println("Age: " + parts[1]);
                    System.out.println("Phone Number: " + parts[2]);
                    System.out.println("Mother's Name: " + parts[3]);
                    return;
                }
            }
            System.out.println("Student details not found for ID: " + studentId);
        } catch (IOException e) {
            System.err.println("Error reading student details file: " + e.getMessage());
        }
    }

}
