import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Login {

    public static void main(String[] args) throws IOException {

        ArrayList<NewAccount> accounts = readAllAccount();
        ArrayList<Donor> donorAccounts = readDonorAccount();
        ArrayList<NGO> NGOAccounts = readNGOAccount();

        for (int i = 0; i < accounts.size(); i++)
            System.out.println(accounts.get(i));

            System.out.println();

        for (int i = 0; i < donorAccounts.size(); i++)
            System.out.println(donorAccounts.get(i));

        System.out.println();

        for (int i = 0; i < NGOAccounts.size(); i++)
            System.out.println(NGOAccounts.get(i));

        Scanner input1 = new Scanner(System.in);
        int choice;

        do {
            System.out.println();
            System.out.println("--------------------------------------");
            System.out.println("Welcome to Aid Distribution System");
            System.out.println("Enter your choice:");
            System.out.println("1: Register new account");
            System.out.println("2: Login account");
            System.out.println("3: Test main 3");
            System.out.println("0: Quit");
            System.out.print("> ");

            System.out.println("a Test test test 1 1 1");
            choice = input1.nextInt();
            System.out.println("b Test test test 1 1 1");

            switch (choice) {
                case 1:
                int loginPage = 1;
                while (loginPage != 0) {
                    System.out.println();
                    System.out.println("Register new account");
                    System.out.print("Choose the account type(Donor/NGO): ");
                    Scanner input2 = new Scanner(System.in);
                    String newType = input2.nextLine();
                    System.out.println(newType);

                    if (!newType.equals("Donor") && !newType.equals("NGO")){
                        System.out.println("Please enter the correct type(Donor/NGO)");
                        System.out.println();
                    }else {
                        System.out.println(newType);
                        if (newType.equals("Donor")) {
                            Scanner input3 = new Scanner(System.in);
                            System.out.print ("Enter new username: ");
                            String username = input3.nextLine();
                            System.out.print ("Enter new password: ");
                            String password = input3.nextLine();
                            System.out.print ("Enter new donor name: ");
                            String name = input3.nextLine();
                            System.out.print ("Enter new donor telephone number (eg: 011-12345): ");      
                            String telephone = input3.nextLine();

                            int count = 0;
                            for (int i = 0; i < accounts.size(); i++){
                                if (username.equals(accounts.get(i).getUsername())){
                                    count = 1;
                                }
                            }
                            if (count == 1) {
                                System.out.println("Username already exist. Please change username");
                            }else{
                                accounts.add(new NewAccount(username, password, name, newType, telephone));
                                saveNewAccountToFile (accounts);
                                loginPage = 0;
                            }
                        }
                        else if (newType.equals("NGO")) {
                            Scanner input4 = new Scanner(System.in);
                            System.out.print ("Enter new username: ");
                            String username = input4.nextLine();
                            System.out.print ("Enter new password: ");
                            String password = input4.nextLine();
                            System.out.print ("Enter new NGO name: ");
                            String name = input4.nextLine();
                            System.out.print ("Enter number of manpower: ");
                            String manpower = input4.nextLine();

                            int count = 0;
                            for (int i = 0; i < accounts.size(); i++){
                                if (username.equals(accounts.get(i).getUsername())){
                                    count = 1;
                                }
                            }
                            if (count == 1) {
                                System.out.println("Username already exist. Please change username");
                            }else{
                                accounts.add(new NewAccount(username, password, name, newType, manpower));
                                saveNewAccountToFile (accounts);
                                loginPage = 0;
                            }


                        }System.out.println ("end registed loop");
                    }System.out.println ("1 end registed loop");
                }System.out.println ("2 end registed loop");
                    break;
                case 2:
                    int nextPage = 1;
                    while (nextPage != 0) {
                        System.out.println();
                        Scanner input5 = new Scanner(System.in);
                        System.out.println("Enter username:");
                        String userName = input5.nextLine();
                        System.out.println("Enter password:");
                        String passWord = input5.nextLine();
                        System.out.println("Enter account type(Donor/NGO): ");
                        String accountType = input5.nextLine();
                        System.out.println();

                        String loginID = (userName + "," + passWord + "," + accountType);

                        for (int i = 0; i < donorAccounts.size(); i++) {
                            if (loginID.equals(donorAccounts.get(i).getDonorLogin())) {
                                String phoneNumber = donorAccounts.get(i).getPhoneNumber();
                                System.out.println("Login Successful Donor");
                                input5.nextLine();
                            }
                        }

                        for (int i = 0; i < NGOAccounts.size(); i++) {
                            if (loginID.equals(NGOAccounts.get(i).getNGOLogin())) {
                                String manpower = NGOAccounts.get(i).getManpower();
                                System.out.println("Login Successful NGO");
                                input5.nextLine();
                            }
                        }

                        if (!accountType.equals("Donor") && !accountType.equals("NGO")) {
                            System.out.println("Please try again and enter the correct type(Donor/NGO)");
                        } else {
                            System.out.println("Invalid username or password");
                            System.out.println();
                            System.out.println("Please try again or register new account");
                            System.out.println("Retry (Press 1)  /  Exit login page (Press 0)");
                            int retry = input5.nextInt();
                            if (retry == 0)
                                nextPage = 0;
                        }
                    }
                    System.out.println("Test test test 1 1 1");
                    break;
                case 3:
                    break;
            }
            System.out.println("Test test test 2 2 2");
            input1.nextLine();
        } while (choice != 0);
        System.out.println("---- Program end ----");
    }

    private static ArrayList<Donor> readDonorAccount() throws IOException {
        ArrayList<Donor> donorAccounts = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("account.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            if (items[3].equals("Donor"))
                donorAccounts.add(new Donor(items[0], items[1], items[2], items[3], items[4]));
        }
        return donorAccounts;
    }

    private static ArrayList<NGO> readNGOAccount() throws IOException {
        ArrayList<NGO> NGOAccounts = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("account.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            if (items[3].equals("NGO"))
                NGOAccounts.add(new NGO(items[0], items[1], items[2], items[3], items[4]));
        }
        return NGOAccounts;
    }

    private static ArrayList<NewAccount> readAllAccount() throws IOException {
        ArrayList<NewAccount> accounts = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("account.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            accounts.add(new NewAccount(items[0], items[1], items[2], items[3], items[4]));

        }
        return accounts;
    }

    private static void saveNewAccountToFile(ArrayList<NewAccount> accounts) throws IOException
    {
        // read donor.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < accounts.size(); i++)
            sb.append (accounts.get(i).toCSVString() + "\n");
        Files.write(Paths.get("account.csv"), sb.toString().getBytes());
    }

}
