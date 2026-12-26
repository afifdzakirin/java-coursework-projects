import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Login {

    public static void main(String[] args) throws IOException {

        Scanner input1 = new Scanner(System.in);
        int choice;
        do {

            ArrayList<NewAccount> accounts = readAllAccount();
            ArrayList<Donor> donorAccounts = readDonorAccount();
            ArrayList<NGO> NGOAccounts = readNGOAccount();
            ArrayList<View> aidsViews = readAllAids();
            ArrayList<View> donorViews = readDonorAids();
            ArrayList<View> NGOViews = readNGOAids();

            for (int i = 0; i < accounts.size(); i++)
                System.out.println(accounts.get(i));
            System.out.println();

            for (int i = 0; i < donorAccounts.size(); i++)
                System.out.println(donorAccounts.get(i));
            System.out.println();

            for (int i = 0; i < NGOAccounts.size(); i++)
                System.out.println(NGOAccounts.get(i));
            System.out.println();

            for (int i = 0; i < aidsViews.size(); i++)
                System.out.println(aidsViews.get(i));
            System.out.println();

            for (int i = 0; i < donorViews.size(); i++)
                System.out.println(donorViews.get(i));
            System.out.println();

            for (int i = 0; i < NGOViews.size(); i++)
                System.out.println(NGOViews.get(i));
            System.out.println();

            System.out.println();
            System.out.println("--------------------------------------");
            System.out.println("Welcome to Aid Distribution System");
            System.out.println("Enter your choice:");
            System.out.println("1: Register new account");
            System.out.println("2: Login account");
            System.out.println("3: Distribution center");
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

                        if (!newType.equals("Donor") && !newType.equals("NGO")) {
                            System.out.println("Please enter the correct type(Donor/NGO)");
                            System.out.println();
                        } else {
                            System.out.println(newType);
                            if (newType.equals("Donor")) {
                                Scanner input3 = new Scanner(System.in);
                                System.out.print("Enter new username: ");
                                String username = input3.nextLine();
                                System.out.print("Enter new password: ");
                                String password = input3.nextLine();
                                System.out.print("Enter new donor name: ");
                                String name = input3.nextLine();
                                System.out.print("Enter new donor telephone number (eg: 011-12345): ");
                                String telephone = input3.nextLine();

                                int count = 0;
                                for (int i = 0; i < accounts.size(); i++) {
                                    if (username.equals(accounts.get(i).getUsername())) {
                                        count = 1;
                                    }
                                }
                                if (count == 1) {
                                    System.out.println("Username already exist. Please change username");
                                } else {
                                    accounts.add(new NewAccount(username, password, name, newType, telephone));
                                    saveNewAccountToFile(accounts);
                                    loginPage = 0;
                                }
                            } else if (newType.equals("NGO")) {
                                Scanner input4 = new Scanner(System.in);
                                System.out.print("Enter new username: ");
                                String username = input4.nextLine();
                                System.out.print("Enter new password: ");
                                String password = input4.nextLine();
                                System.out.print("Enter new NGO name: ");
                                String name = input4.nextLine();
                                System.out.print("Enter number of manpower: ");
                                String manpower = input4.nextLine();

                                int count = 0;
                                for (int i = 0; i < accounts.size(); i++) {
                                    if (username.equals(accounts.get(i).getUsername())) {
                                        count = 1;
                                    }
                                }
                                if (count == 1) {
                                    System.out.println("Username already exist. Please change username");
                                } else {
                                    accounts.add(new NewAccount(username, password, name, newType, manpower));
                                    saveNewAccountToFile(accounts);
                                    loginPage = 0;
                                }

                            }
                            System.out.println("end registed loop");
                        }
                        System.out.println("1 end registed loop");
                    }
                    System.out.println("2 end registed loop");
                    break;
                case 2:
                    int nextPage1 = 1;
                    while (nextPage1 != 0) {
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

                                int nextPage2 = 1;
                                Scanner input6 = new Scanner(System.in);
                                int choice1;
                                while (nextPage2 != 0) {
                                    System.out.println();
                                    System.out.println("Donor page");
                                    System.out.println("Donor name:" + donorAccounts.get(i).getName());
                                    System.out.println("Phone number:" + donorAccounts.get(i).getPhoneNumber());
                                    System.out.println();
                                    System.out.println("1: Enter aids to donate");
                                    System.out.println("2: View the list of aids");
                                    System.out.println("0: Quit");
                                    System.out.print("> ");

                                    choice1 = input6.nextInt();

                                    switch (choice1) {
                                        case 0:
                                            nextPage2 = 0;
                                            break;
                                        case 1:
                                            System.out.println();
                                            System.out.println("Enter aids code to donote (C, M, S, T)");
                                            System.out.println(
                                                    "Guidance: C = Clothes, M = Medicine, S = Shoes, T = Tissue");
                                            String aidName = input6.next();
                                            System.out.println("Quantity: ");
                                            String quantity = input6.next();
                                            System.out.println();
                                            int aidQuantity = Integer.parseInt(quantity);

                                            if (!aidName.equals("C") && !aidName.equals("M") && !aidName.equals("S")
                                                    && !aidName.equals("T")) {
                                                System.out.println("Please enter the correct code(C, M, S, T)");
                                                System.out.println();
                                            } else {
                                                donorViews.add(new View(donorAccounts.get(i).getName(),
                                                        donorAccounts.get(i).getPhoneNumber(), aidName, aidQuantity,
                                                        "-", "-"));
                                                saveDonorAidToFile(donorViews);
                                            }
                                            System.out.println("Press 1 to continue");
                                            input6.nextInt();
                                            break;

                                        case 2:
                                            System.out.println();
                                            System.out.println(
                                                    "Guidance: C = Clothes, M = Medicine, S = Shoes, T = Tissue");
                                            System.out.println();
                                            System.out.println(
                                                    "Donor      Phone Number     Aids Name     Quantity     Receiver    Manpower");
                                            for (int j = 0; j < donorViews.size(); j++)
                                                System.out.println(donorViews.get(j));
                                            System.out.println();
                                            System.out.println("Press 1 to continue");
                                            input6.nextInt();
                                            break;
                                        default : System.out.println("Please enter the right choice"); break;
                                    }
                                }
                                input5.nextLine();
                            }
                        }

                        for (int i = 0; i < NGOAccounts.size(); i++) {
                            if (loginID.equals(NGOAccounts.get(i).getNGOLogin())) {
                                String manpower = NGOAccounts.get(i).getManpower();
                                System.out.println("Login Successful NGO");

                                int nextPage2 = 1;
                                Scanner input6 = new Scanner(System.in);
                                int choice1;
                                while (nextPage2 != 0) {
                                    System.out.println();
                                    System.out.println("NGO page");
                                    System.out.println("NGO name:" + NGOAccounts.get(i).getName());
                                    System.out.println("Manpower:" + NGOAccounts.get(i).getManpower());
                                    System.out.println();
                                    System.out.println("1: Enter aids to receive");
                                    System.out.println("2: View the list of aids");
                                    System.out.println("0: Quit");
                                    System.out.print("> ");

                                    choice1 = input6.nextInt();

                                    switch (choice1) {
                                        case 0:
                                            nextPage2 = 0;
                                            break;
                                        case 1:
                                            System.out.println();
                                            System.out.println("Enter aids code to donote (C, M, S, T)");
                                            System.out.println(
                                                    "Guidance: C = Clothes, M = Medicine, S = Shoes, T = Tissue");
                                            String aidName = input6.next();
                                            System.out.println("Quantity: ");
                                            String quantity = input6.next();
                                            System.out.println();
                                            int aidQuantity = Integer.parseInt(quantity);

                                            if (!aidName.equals("C") && !aidName.equals("M") && !aidName.equals("S")
                                                    && !aidName.equals("T")) {
                                                System.out.println("Please enter the correct code(C, M, S, T)");
                                                System.out.println();
                                            } else {
                                                NGOViews.add(new View(NGOAccounts.get(i).getName(),
                                                        NGOAccounts.get(i).getManpower(), aidName, aidQuantity, "-",
                                                        "-"));
                                                saveNGOAidToFile(NGOViews);
                                            }
                                            System.out.println("Press 1 to continue");
                                            input6.nextInt();

                                            break;

                                        case 2:
                                            System.out.println();
                                            System.out.println(
                                                    "Guidance: C = Clothes, M = Medicine, S = Shoes, T = Tissue");
                                            System.out.println();
                                            System.out.println(
                                                    "NGO      Manpower     Aids Name     Quantity       Donor         Phone Number");
                                            for (int j = 0; j < NGOViews.size(); j++)
                                                System.out.println(NGOViews.get(j));
                                            System.out.println();
                                            System.out.println("Press 1 to continue");
                                            input6.nextInt();
                                            break;
                                            default : System.out.println("Please enter the right choice"); break;
                                    }
                                }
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
                                nextPage1 = 0;
                        }
                    }
                    System.out.println("Test test test 1 1 1");
                    break;
                case 3:
                int nextPage3 = 1;
                    while (nextPage3 != 0) {
                        Scanner input7 = new Scanner(System.in);
                        int choice2;
                        System.out.println();
                        System.out.println("Distribution center");
                        System.out.println("Enter your choice:");
                        System.out.println("1: View all aids");
                        System.out.println("2: Match aids");
                        System.out.println("0: Quit");
                        System.out.print("> ");

                        choice2 = input1.nextInt();

                        switch (choice2) {
                            case 0: 
                            nextPage3 = 0;
                            break;
                            case 1: 
                            System.out.println();
                                            System.out.println(
                                                    "Guidance: C = Clothes, M = Medicine, S = Shoes, T = Tissue");
                                            System.out.println();
                                            System.out.println(
                                                    "Donor      Phone Number     Aids Name     Quantity     Receiver    Manpower");
                                            for (int i = 0; i < aidsViews.size(); i++) {
                                                System.out.println(aidsViews.get(i));
                                                System.out.println();
                                            }
                                            System.out.println("Press 1 to continue");
                                            input7.nextInt();
                                            System.out.println();
                            break;
                            case 2: 
                            /////////////////////////////////////////////////
                            break;
                            default : System.out.println("Please enter the right choice"); break;

                        }

                    }
                    break;
                    default : System.out.println("Please enter the right choice"); break;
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

    private static ArrayList<View> readDonorAids() throws IOException {
        ArrayList<View> donorViews = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("donorAids.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            int quantity = Integer.parseInt(items[3]); // convert String to int
            /*
             * if (items[4].equals("empty")) {
             * items[4] = "";
             * items[5] = "";
             * }
             */
            donorViews.add(new View(items[0], items[1], items[2], quantity, items[4], items[5]));
        }
        return donorViews;
    }

    private static ArrayList<View> readNGOAids() throws IOException {
        ArrayList<View> NGOViews = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("NGOAids.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            int quantity = Integer.parseInt(items[3]); // convert String to int
            /*
             * if (items[4].equals("empty")) {
             * items[4] = "";
             * items[5] = "";
             * }
             */
            NGOViews.add(new View(items[0], items[1], items[2], quantity, items[4], items[5]));
        }
        return NGOViews;
    }

    private static ArrayList<View> readAllAids() throws IOException {
        ArrayList<View> aidsViews = new ArrayList<>();

        List<String> lines1 = Files.readAllLines(Paths.get("donorAids.csv"));
        for (int i = 0; i < lines1.size(); i++) {
            // split a line by comma
            String[] items1 = lines1.get(i).split(",");
            int quantity1 = Integer.parseInt(items1[3]); // convert String to int
            aidsViews.add(new View(items1[0], items1[1], items1[2], quantity1, items1[4], items1[5]));
        }

        List<String> lines2 = Files.readAllLines(Paths.get("aids.csv"));
        for (int j = 0; j < lines2.size(); j++) {
            // split a line by comma
            String[] items2 = lines2.get(j).split(",");
            int quantity2 = Integer.parseInt(items2[3]); // convert String to int
            if (items2[4].equals("-")) {
                aidsViews.add(new View(items2[5], items2[4], items2[2], quantity2, items2[0], items2[1]));
            }
        }
        return aidsViews;
    }

    private static void saveNewAccountToFile(ArrayList<NewAccount> accounts) throws IOException {
        // read donor.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < accounts.size(); i++)
            sb.append(accounts.get(i).toCSVString() + "\n");
        Files.write(Paths.get("account.csv"), sb.toString().getBytes());
    }

    private static void saveDonorAidToFile(ArrayList<View> accounts) throws IOException {
        // read donor.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < accounts.size(); i++)
            sb.append(accounts.get(i).toCSVString() + "\n");
        Files.write(Paths.get("donorAids.csv"), sb.toString().getBytes());
    }

    private static void saveNGOAidToFile(ArrayList<View> accounts) throws IOException {
        // read NGO.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < accounts.size(); i++)
            sb.append(accounts.get(i).toCSVString() + "\n");
        Files.write(Paths.get("NGOAids.csv"), sb.toString().getBytes());
    }

}
