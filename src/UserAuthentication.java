import java.util.Scanner;

public class UserAuthentication extends User{
    public UserAuthentication(String fileName) {
        super(fileName);
    }

    public void signUp(Scanner scanner) {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        if (userCredentials.containsKey(username)) {
            System.out.println("Username already exists. Please choose another username.");
            return;
        }

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        writeToFile(username, password);
        System.out.println("Sign up successful!");
    }

    public boolean signIn(Scanner scanner) {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        return authenticate(username, password);
    }
}

