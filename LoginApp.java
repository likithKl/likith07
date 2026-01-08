import java.util.Scanner;

public class LoginApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Predefined credentials
        String correctUser = "admin";
        String correctPass = "password123";

        System.out.print("Enter Username: ");
        String username = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        if (username.equals(correctUser) && password.equals(correctPass)) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Access Denied");
        }
        scanner.close();
    }
}