import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LoginSystem {
    public static void main(String[] args) {
        // Dummy credentials
        Map<String, String> credentials = new HashMap<>();
        credentials.put("admin", "admin123");
        credentials.put("user", "password");
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- Simple Login System ---");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        // Validation using string comparison
        if (credentials.containsKey(username) && credentials.get(username).equals(password)) {
            System.out.println("Login successful! Welcome, " + username + ".");
        } else {
            System.out.println("Login failed! Invalid username or password.");
        }
        scanner.close();
    }
}
