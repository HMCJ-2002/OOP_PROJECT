
import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class User {
    protected final String FILE_NAME;
    protected final Map<String, String> userCredentials;

    public User(String fileName) {
        this.FILE_NAME = fileName;
        this.userCredentials = new HashMap<>();
        loadUserCredentials();
    }

    protected void loadUserCredentials() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    userCredentials.put(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    protected void writeToFile(String username, String password) {
        try (FileWriter writer = new FileWriter(FILE_NAME, true);
             BufferedWriter bufferedWriter = new BufferedWriter(writer)) {
            bufferedWriter.write(username + "," + password + "\n");
            userCredentials.put(username, password);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

    public boolean authenticate(String username, String password) {
        String storedPassword = userCredentials.get(username);
        return storedPassword != null && storedPassword.equals(password);
    }
}
