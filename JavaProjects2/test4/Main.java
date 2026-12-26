import java.io.IOException;
import java.util.Scanner;



public class Main {

    public static void main(String[] args) throws IOException {
        Scanner input1 = new Scanner(System.in);
        int choice1;
        int page1 = 1;

        // main page
        while (page1 != 0) {
            System.out.println();
            System.out.println("--------------------------------------");
            System.out.println("Welcome to Aid Distribution System");
            System.out.println("Enter your choice:");
            System.out.println("1: Register new account");
            System.out.println("2: Login account");
            System.out.println("3: Distribution center");
            System.out.println("0: Quit");
            System.out.print("> ");

            choice1 = input1.nextInt();
            System.out.println();

            // register
            if (choice1 == 1) {
                Menu.registerMenu();
            }

            // login 
            else if (choice1 == 2) {
                Menu.loginMenu();
            }

            // Distribution center - DC
            else if (choice1 == 3) {
                Menu.DCMenu();
            }

            else if (choice1 == 0) {
                System.out.println("Quit"); // test
                page1 = 0;
            } else {
                System.out.println("Please enter the right choice");
            }
        }
        System.out.println();
        System.out.println("------- Program end -------");
    }

}