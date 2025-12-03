import java.util.Scanner;


public class UserInterface {
    public static void main(String[] args) {
        UserAuthentication userAuth = new UserAuthentication("user_credentials.txt");

        Student studentSystem = new Student("user_credentials.txt", "student_marks.txt", "student_details.txt", "teacher_details.txt", "classes.txt");

        Teacher teacherSystem = new Teacher("user_credentials.txt", "student_marks.txt", "teacher_details.txt", "classes.txt");

        NonAcademicStaff nonAcademicStaffSystem = new NonAcademicStaff("user_credentials.txt", "teacher_details.txt", "classes.txt");

        Scanner scanner = new Scanner(System.in);
            System.out.println("..................................................");
            System.out.println(":            STUDENT MANAGEMENT SYSTEM           :");
            System.out.println(":................................................:");
        while (true) {
            System.out.println("        1. FOR NEW USERS");
            System.out.println("        2. FOR STUDENTS");
            System.out.println("        3. FOR TEACHERS");
            System.out.println("        4. FOR STAFF");
            System.out.println("        5. EXIT");
            System.out.print("          ENTER YOUR CHOICE: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    userAuthOperation(userAuth, scanner);
                    break;
                case 2:
                    studentSystemOperation(studentSystem, scanner);
                    break;
                case 3:
                    if (teacherSystem.signIn(scanner)) {
                        teacherSystemOperation(teacherSystem, scanner);
                    }
                    break;
                case 4:
                    if (nonAcademicStaffSystem.signIn(scanner)) {
                        nonAcademicStaffSystemOperation(nonAcademicStaffSystem, scanner);
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void userAuthOperation(UserAuthentication userAuth, Scanner scanner) {
        System.out.println("1. Sign Up");
        System.out.println("2. Sign In");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                userAuth.signUp(scanner);
                break;
            case 2:
                if (!userAuth.signIn(scanner)) {
                    System.out.println("Sign in failed.");
                }
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    private static void studentSystemOperation(Student studentSystem, Scanner scanner) {
        System.out.println("1. Check My mark");
        System.out.println("2. Add My Details");
        System.out.println("3. Check Teacher Details");
        System.out.println("4. Check assign Teacher for class ");


        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1:
                studentSystem.studentLogin(scanner);
                break;
            case 2:
                studentSystem.addStudentDetails(scanner);
                break;
            case 3:
                studentSystem.displayTeacherDetails(scanner);
                break;
            case 4:
                studentSystem.displayAssignedTeacher(scanner);
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }


    private static void nonAcademicStaffSystemOperation(NonAcademicStaff nonAcademicStaffSystem, Scanner scanner) {
        System.out.println("1. Add Teacher Details");
        System.out.println("2. Assign Teacher to Class");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                nonAcademicStaffSystem.addTeacherDetails(scanner);
                break;
            case 2:
                nonAcademicStaffSystem.assignTeacherToClass(scanner);
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    private static void teacherSystemOperation(Teacher teacherSystem, Scanner scanner) {
        System.out.println("1. Update Student Marks");
        System.out.println("2. Check Student Details");
        System.out.println("3. Check Assigned Teacher for other Class");
        System.out.println("4. Check Assigned class for me");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                teacherSystem.updateStudentMarks(scanner);
                break;
            case 2:
                teacherSystem.checkStudentDetails(scanner);
                break;
            case 3:
                teacherSystem.displayAssignedTeacherForClass(scanner);
                break;
            case 4:
                if (teacherSystem.signIn(scanner)) {
                    System.out.print("Enter your name: ");
                    String teacherName = scanner.nextLine();
                    teacherSystem.displayAssignedClassForTeacher(teacherName);
                }
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }
}
