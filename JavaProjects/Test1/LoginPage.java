import java.util.Scanner;

public class LoginPage {
    public static void main(String[] args) {
        
        try(Scanner scanner = new Scanner(System.in)) {

            System.out.println("Enter username:");
            String userName = scanner.nextLine();

            System.out.println("Enter password:");
            String passWord = scanner.nextLine();

            if ("afif".equals(userName) && "123".equals(passWord)) {
                System.out.println("Login Successful");
            }
            else {
                System.out.println("Invalid username or password");
            }
        }
    }
}

