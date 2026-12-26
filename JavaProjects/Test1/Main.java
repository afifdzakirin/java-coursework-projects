import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Load donor data from file...");
        System.out.println("Donor  Phone          Aids        Quantity");
        ArrayList<Donor> donor = readDonorFromFile();
        for (int i = 0; i < donor.size(); i++)
            System.out.println(donor.get(i));
        System.out.println();

        ArrayList<Account> accounts = readAccount();

        for (int i = 0; i < accounts.size(); i++)
            System.out.println(accounts.get(i));

        Scanner input1 = new Scanner(System.in);
        int mainPage;

        do {
            System.out.println("Welcome to Aid Distribution System");
            System.out.println("Enter your choice:");
            System.out.println("1: Register new account");
            System.out.println("2: Login account");
            System.out.println("3: Test main 3");
            System.out.println("0: Quit");
            System.out.print("> ");

            mainPage = input1.nextInt();

            switch (mainPage) {
                case 1:
                    System.out.println("Test main login");
                    Scanner input2 = new Scanner(System.in);
                    System.out.print ("Enter new username: ");
                    String username = input2.nextLine();
                    System.out.print ("Enter password: ");      
                    String password = input2.nextLine();;
                    System.out.print ("Enter the account type(Donor/NGO): ");   
                    String type = input2.nextLine();
                    accounts.add (new Account(username, password, type));
                    saveAccountToFile (accounts);
                                break;
                case 2:
                    try (Scanner scanner = new Scanner(System.in)) {

                        System.out.println("Enter username:");
                        String userName = scanner.nextLine();

                        System.out.println("Enter password:");
                        String passWord = scanner.nextLine();

                        System.out.println("Enter account type(Donor/NGO): ");
                        String accountType = scanner.nextLine();

                        if (accountType.equals("Donor")) {
                            for (int i = 0; i < accounts.size(); i++) {
                                if (userName.equals(accounts.g-et(i).getUsername()) &&
                                        passWord.equals(accounts.get(i).getPassword()) &&
                                        accountType.equals(accounts.get(i).getType())) {
                                    System.out.println("Login Successful Donor");
                                    Scanner input = new Scanner(System.in);
                                    int choice;
                                    do {
                                        System.out.println("Enter your choice:");
                                        System.out.println("1: Test 1");
                                        System.out.println("2: Test 2");
                                        System.out.println("2: Test 3");
                                        System.out.println("0: Quit");
                                        System.out.print("> ");
                                        choice = input.nextInt();

                                        switch (choice) {
                                            case 1:
                                                System.out.println("Donor 1");
                                                for (int count = 0; count < donor.size(); count++)
                                                    System.out.println(donor.get(count));
                                                break;
                                            case 2:
                                                System.out.println("Donor 2");
                                                break;
                                            case 3:
                                                System.out.println("Donor 3");
                                                break;
                                        }
                                    } while (choice != 0);
                                }
                            }
                        } else if (accountType.equals("NGO")) {
                            for (int i = 0; i < accounts.size(); i++) {
                                if (userName.equals(accounts.get(i).getUsername()) &&
                                        passWord.equals(accounts.get(i).getPassword()) &&
                                        accountType.equals(accounts.get(i).getType())) {
                                    System.out.println("Login Successful NGO");
                                    Scanner input = new Scanner(System.in);
                                    int choice;
                                    do {
                                        System.out.println("Enter your choice:");
                                        System.out.println("1: Test 1");
                                        System.out.println("2: Test 2");
                                        System.out.println("2: Test 3");
                                        System.out.println("0: Quit");
                                        System.out.print("> ");
                                        choice = input.nextInt();

                                        switch (choice) {
                                            case 1:
                                                System.out.println("NGO 1");
                                                break;
                                            case 2:
                                                System.out.println("NGO 2");
                                                break;
                                            case 3:
                                                System.out.println("NGO 3");
                                                break;
                                        }
                                    } while (choice != 0);
                                }
                            }
                        } else {
                            System.out.println("Invalid username or password");
                        }
                        System.out.println("1");
                    }
                    System.out.println("2");
                    break;
                case 3:
                    System.out.println("Test main 3");
                    break;
            }
        } while (mainPage != 0);System.out.println("....Program End....");
    }

    private static ArrayList<Account> readAccount() throws IOException {
        ArrayList<Account> accounts = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("account.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            accounts.add(new Account(items[0], items[1], items[2]));
        }
        return accounts;
    }

    private static ArrayList<Donor> readDonorFromFile() throws IOException {
        ArrayList<Donor> donor = new ArrayList<>();

        // read donor.csv into a list of lines
        List<String> lines = Files.readAllLines(Paths.get("donor.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            int quantity = Integer.parseInt(items[3]); // convert String to int
            donor.add(new Donor(items[0], items[1], items[2], quantity));
        }
        return donor;
    }

    private static void saveAccountToFile(ArrayList<Account>accounts)  throws IOException
    {
        // read account.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < accounts.size(); i++)
            sb.append (accounts.get(i).toCSVString() + "\n");
        Files.write(Paths.get("account.csv"), sb.toString().getBytes());
    }
}
