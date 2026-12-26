import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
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

                System.out.println("Register"); // test
                Scanner input2 = new Scanner(System.in);
                String choice2;
                int page2 = 1;

                while (page2 != 0) {
                    ArrayList<NewAccount> accounts = readAllAccount();
                    System.out.println();
                    System.out.println("Choose the account type(Donor/NGO): ");
                    System.out.print("> ");

                    choice2 = input2.next();

                    // register donor
                    if (choice2.toLowerCase().equals("donor")) {
                        System.out.println("Register - donor"); // test

                        System.out.println();
                        Scanner input3 = new Scanner(System.in);
                        System.out.print("Enter new username: ");
                        String username = input3.nextLine();
                        System.out.print("Enter new password: ");
                        String password = input3.nextLine();
                        System.out.print("Enter new donor name: ");
                        String name = input3.nextLine();
                        System.out.print("Enter donor telephone number (eg: 011-12345): ");
                        String telephone = input3.nextLine();
                        System.out.println();

                        int count = 0;
                        for (int i = 0; i < accounts.size(); i++) {
                            if (username.equals(accounts.get(i).getUsername())) {
                                count = 1;
                            }
                        }
                        if (count == 1) {
                            System.out.println("Username already exist. Please change username");
                        } else {
                            accounts.add(new NewAccount(username, password, name, "Donor", telephone));
                            System.out.println("Account successfully registered!");
                            saveNewAccountToFile(accounts);
                            page2 = 0;
                        }

                    }

                    // register NGO
                    else if (choice2.toLowerCase().equals("ngo")) {
                        System.out.println("Register - NGO"); // test

                        System.out.println();
                        Scanner input3 = new Scanner(System.in);
                        System.out.print("Enter new username: ");
                        String username = input3.nextLine();
                        System.out.print("Enter new password: ");
                        String password = input3.nextLine();
                        System.out.print("Enter new NGO name: ");
                        String name = input3.nextLine();
                        System.out.print("Enter number of manpower: ");
                        String manpower = input3.nextLine();
                        System.out.println();

                        int count = 0;
                        for (int i = 0; i < accounts.size(); i++) {
                            if (username.equals(accounts.get(i).getUsername())) {
                                count = 1;
                            }
                        }
                        if (count == 1) {
                            System.out.println("Username already exist. Please change username");
                        } else {
                            accounts.add(new NewAccount(username, password, name, "NGO", manpower));
                            System.out.println("Account successfully registered!");
                            saveNewAccountToFile(accounts);
                            page2 = 0;
                        }
                    }

                    else {
                        System.out.println();
                        System.out.println("Please enter the right type");
                        System.out.println("1: Register again");
                        System.out.println("0: Go to main menu");
                        System.out.print("> ");

                        int exit = input2.nextInt();
                        if (exit == 0) {
                            page2 = 0;
                        }
                    }
                }
            }

            // login
            else if (choice1 == 2) {
                System.out.println("Login account"); // test
                Scanner input3 = new Scanner(System.in);
                String choice3;
                int page3 = 1;

                while (page3 != 0) {
                    ArrayList<NewAccount> accounts = readAllAccount();
                    NewAccount currentID = new NewAccount();
                    System.out.println();
                    System.out.println("Choose the account type(Donor/NGO): ");
                    System.out.print("> ");

                    choice3 = input3.next();

                    // login donor
                    if (choice3.toLowerCase().equals("donor")) {
                        System.out.println("Register - donor"); // test

                        System.out.println();
                        Scanner input5 = new Scanner(System.in);
                        System.out.println("Enter username:");
                        String userName = input5.nextLine();
                        System.out.println("Enter password:");
                        String passWord = input5.nextLine();
                        System.out.println();

                        String loginID = (userName + "," + passWord + "," + "Donor");

                        for (int i = 0; i < accounts.size(); i++) {
                            if (loginID.equals(accounts.get(i).getLoginID())) {
                                currentID = accounts.get(i);
                                System.out.println("Login Successful Donor");

                                // donor page
                                Scanner input4 = new Scanner(System.in);
                                int choice4;
                                do {
                                    ArrayList<Donor> donorViews = readDonorAids();
                                    ArrayList<Match> allMatch = readMatchFile();

                                    System.out.println();
                                    System.out.println("Donor page");
                                    System.out.println("Donor name: " + currentID.getName());
                                    System.out.println("Phone number: " + currentID.getAccountInfo());
                                    System.out.println();
                                    System.out.println("Enter your choice:");
                                    System.out.println("1: Enter aids to donate");
                                    System.out.println("2: View the list of aids");
                                    System.out.println("0: Quit to main menu");
                                    System.out.print("> ");

                                    choice4 = input4.nextInt();
                                    switch (choice4) {

                                        // donor donate aids
                                        case 1:
                                            System.out.println("donor donate aids"); // test
                                            System.out.println();
                                            System.out.println("Enter aids to donate ");
                                            String aidName = input4.next();
                                            System.out.println("Quantity: ");
                                            String quantity = input4.next();
                                            System.out.println();
                                            int aidQuantity = Integer.parseInt(quantity);

                                            donorViews.add(new Donor(currentID.getName(),currentID.getAccountInfo(), aidName.toUpperCase(), aidQuantity, "Available"));
                                            saveDonorAidToFile(donorViews);
                                            System.out.println("Donation is successful");
                                            
                                            break;

                                        // donor view aids
                                        case 2:
                                            System.out.println("donor view aids"); // test
                                            System.out.println();
                                            System.out.println("Donor      Phone          Aids         Quantity NGO          Manpower  Status");
                                            System.out.println("---------- -------------- ------------ -------- ------------ --------- ----------");
                                            for (int iMatch = 0; iMatch < allMatch.size(); iMatch++) {
                                                if (currentID.getName().equals(allMatch.get(iMatch).getDonor())) {
                                                    System.out.printf("%-10s %-14s %-10s %10d %-10s %10d %-10s %n",
                                                    allMatch.get(iMatch).getDonor(),allMatch.get(iMatch).getPhone(),allMatch.get(iMatch).getAids(),
                                                    allMatch.get(iMatch).getQuantity(),allMatch.get(iMatch).getNGO(),allMatch.get(iMatch).getManpower(),
                                                    allMatch.get(iMatch).getStatus());
                                                }
                                            }
                                            for (int iAids = 0; iAids < donorViews.size();) {
                                                if (currentID.getName().equals(donorViews.get(iAids).getName())) {
                                                    System.out.printf("%-10s %-14s %-10s %10d %-10s %10s %-10s %n",
                                                    donorViews.get(iAids).getName(),donorViews.get(iAids).getPhoneNumber(),donorViews.get(iAids).getAids(),
                                                    donorViews.get(iAids).getQuantity(), "--" , "--", donorViews.get(iAids).getStatus());
                                                }
                                                iAids++;
                                            }

                                            break;

                                        case 0:
                                            System.out.println("Quit"); // test
                                            break;

                                        default:
                                            System.out.println("Please enter the right choice");
                                            break;
                                    }
                                } while (choice4 != 0);

                            }
                        }
                        if (currentID.getLoginID().equals(loginID)) {
                            page3 = 0;
                        } else {
                            System.out.println("Invalid username or password");
                            System.out.println("Please try again. Return to main menu");
                            page3 = 0;
                        }
                    }

                    // login NGO
                    else if (choice3.toLowerCase().equals("ngo")) {
                        System.out.println("Register - NGO"); // test

                        System.out.println();
                        Scanner input5 = new Scanner(System.in);
                        System.out.println("Enter username:");
                        String userName = input5.nextLine();
                        System.out.println("Enter password:");
                        String passWord = input5.nextLine();
                        System.out.println();

                        String loginID = (userName + "," + passWord + "," + "NGO");

                        for (int i = 0; i < accounts.size(); i++) {
                            if (loginID.equals(accounts.get(i).getLoginID())) {
                                currentID = accounts.get(i);
                                System.out.println("Login Successful NGO");

                                // NGO page
                                Scanner input4 = new Scanner(System.in);
                                int choice4;
                                do {
                                    ArrayList<NGO> NGOViews = readNGOAids();
                                    ArrayList<Match> allMatch = readMatchFile();

                                    System.out.println();
                                    System.out.println("NGO page");
                                    System.out.println("NGO name: " + currentID.getName());
                                    System.out.println("Manpower: " + currentID.getAccountInfo());
                                    System.out.println();
                                    System.out.println("Enter your choice:");
                                    System.out.println("1: Enter aids to receive");
                                    System.out.println("2: View the list of aids");
                                    System.out.println("0: Quit to main menu");
                                    System.out.print("> ");

                                    choice4 = input4.nextInt();
                                    switch (choice4) {

                                        // NGO receive aids
                                        case 1:
                                            System.out.println("NGO receive aids"); // test
                                            System.out.println();
                                            System.out.println("Enter aids to request ");
                                            String aidName = input4.next();
                                            System.out.println("Quantity: ");
                                            String quantity = input4.next();
                                            System.out.println();
                                            int aidQuantity = Integer.parseInt(quantity);

                                            NGOViews.add(new NGO(currentID.getName(),currentID.getAccountInfo2(), aidName.toUpperCase(), aidQuantity, "Waiting"));
                                            saveNGOAidToFile(NGOViews);
                                            System.out.println("Donation to be received is registered");

                                            break;

                                        // NGO view aids
                                        case 2:
                                            System.out.println("NGO view aids"); // test
                                            System.out.println();
                                            System.out.println("NGO          Manpower Aids         Quantity Donor          Phone       Status");
                                            System.out.println("--------------------- ----------- --------- ---------- -------------- ----------");
                                            for (int iMatch = 0; iMatch < allMatch.size(); iMatch++) {
                                                if (currentID.getName().equals(allMatch.get(iMatch).getNGO())) {
                                                    System.out.printf("%-10s %10d %-10s %10d %-10s %-14s %-10s %n",
                                                    allMatch.get(iMatch).getNGO(),allMatch.get(iMatch).getManpower(),allMatch.get(iMatch).getAids(),
                                                    allMatch.get(iMatch).getQuantity(),allMatch.get(iMatch).getDonor(),allMatch.get(iMatch).getPhone(),
                                                    allMatch.get(iMatch).getStatus());
                                                }
                                            }
                                            for (int iAids = 0; iAids < NGOViews.size();) {
                                                if (currentID.getName().equals(NGOViews.get(iAids).getName())) {
                                                    System.out.printf("%-10s %10d %-10s %10d %-10s %-14s %-10s %n",
                                                    NGOViews.get(iAids).getName(),NGOViews.get(iAids).getManpower(),NGOViews.get(iAids).getAids(),
                                                    NGOViews.get(iAids).getQuantity(), "--" , "--", NGOViews.get(iAids).getStatus());
                                                }
                                                iAids++;
                                            }
                                            break;

                                        case 0:
                                            System.out.println("Quit"); // test
                                            break;

                                        default:
                                            System.out.println("Please enter the right choice");
                                            break;
                                    }

                                } while (choice4 != 0);
                                page3 = 0;
                            }
                        }
                        if (currentID.getLoginID().equals(loginID)) {
                            page3 = 0;
                        } else {
                            System.out.println("Invalid username or password");
                            System.out.println("Please try again. Return to main menu");
                            page3 = 0;
                        }
                    }

                    else {
                        System.out.println();
                        System.out.println("Please enter the right type");
                        System.out.println("1: Login again");
                        System.out.println("0: Go to main menu");
                        System.out.print("> ");

                        int exit = input3.nextInt();
                        if (exit == 0) {
                            page3 = 0;
                        }
                    }
                }
            }

            // Distribution center - DC
            else if (choice1 == 3) {
                System.out.println("Distribution center"); // test
                Scanner input5 = new Scanner(System.in);
                int choice5;
                int page4 = 1;

                while (page4 != 0) {
                    System.out.println();
                    System.out.println("Distribution center page");
                    System.out.println();
                    System.out.println("Enter your choice:");
                    System.out.println("1: Vies all aids");
                    System.out.println("2: Match aids");
                    System.out.println("3: Collection center");
                    System.out.println("0: Quit to main menu");
                    System.out.print("> ");

                    choice5 = input5.nextInt();

                    // DC view aids
                    if (choice5 == 1) {
                        ArrayList<Match> allMatch = readMatchFile();
                        System.out.println("DC - view aids"); // test
                        System.out.println();
                        System.out.println("Donor      Phone          Aids         Quantity NGO          Manpower  Status");
                        System.out.println("---------- -------------- ------------ -------- ------------ --------- ----------");
                        for (int iMatch = 0; iMatch < allMatch.size(); iMatch++) {
                            System.out.printf("%-10s %-14s %-10s %10d %-10s %10d %-10s %n",
                                                    allMatch.get(iMatch).getDonor(),allMatch.get(iMatch).getPhone(),allMatch.get(iMatch).getAids(),
                                                    allMatch.get(iMatch).getQuantity(),allMatch.get(iMatch).getNGO(),allMatch.get(iMatch).getManpower(),
                                                    allMatch.get(iMatch).getStatus());
                        }
                    }

                    // DC match aids
                    else if (choice5 == 2) {
                        System.out.println("DC - match aids"); // test

                    }
                    // DC collection center
                    else if (choice5 == 3) {
                        System.out.println("DC - collection center"); // test
                        Scanner input6 = new Scanner(System.in);
                        String choice6;
                        int page6 = 1;
                        while (page6 != 0) {
                            System.out.println();
                            System.out.println("Choose the collection type(FIFO/Priority): ");
                            System.out.println("*Note: FIFO = First In First Out");
                            System.out.print("> ");
        
                            choice6 = input6.next();

                            // DC FIFO
                            if (choice6.toLowerCase().equals("fifo")) {
                                System.out.println("DC - FIFO"); // test
                                Scanner input4 = new Scanner(System.in);
                                int choice7;
                                do {
                                    ArrayList<Donor> donorViews = readDonorAids();
                                    ArrayList<Match> allMatch = readMatchFile();

                                    System.out.println();
                                    System.out.println("DC RECORDS");
                                    System.out.println("Donor      Phone          Aids         Quantity NGO          Manpower  Status");
                                    System.out.println("---------- -------------- ------------ -------- ------------ --------- ----------");
                                    for (int iMatch = 0; iMatch < allMatch.size(); iMatch++) {
                                            System.out.printf("%-10s %-14s %-10s %10d %-10s %10d %-10s %n",
                                            allMatch.get(iMatch).getDonor(),allMatch.get(iMatch).getPhone(),allMatch.get(iMatch).getAids(),
                                            allMatch.get(iMatch).getQuantity(),allMatch.get(iMatch).getNGO(),allMatch.get(iMatch).getManpower(),
                                            allMatch.get(iMatch).getStatus());

                                    }
                                    for (int iAids = 0; iAids < donorViews.size();iAids++) {
                                            System.out.printf("%-10s %-14s %-10s %10d %-10s %10s %-10s %n",
                                            donorViews.get(iAids).getName(),donorViews.get(iAids).getPhoneNumber(),donorViews.get(iAids).getAids(),
                                            donorViews.get(iAids).getQuantity(), "--" , "--", donorViews.get(iAids).getStatus());
                                    }

                                    System.out.println();
                                    System.out.println("FIFO queue: [xxx]");
                                    System.out.println("Option");
                                    System.out.println("1 - Enqueue an NGO");
                                    System.out.println("2 - Dequeue an NGO");
                                    System.out.println("0 - Exit");
                                    System.out.print("Command > ");

                                    choice7 = input4.nextInt();

                                    switch(choice7){
                                        case 1:
                                        System.out.println("Enqueue an NGO"); // test
                                        break;

                                        case 2:
                                        System.out.println("Dequeue an NGO"); // test
                                        break;

                                        case 0:
                                        System.out.println("Quit"); // test
                                        break;

                                    default:
                                        System.out.println("Please enter the right choice");
                                        break;
                                    }

                                } while (choice7 != 0);
                                page6 = 0;
                            }

                            // DC Priority
                            else if (choice6.toLowerCase().equals("priority")) {
                                System.out.println("DC - Priority"); // test
                                Scanner input4 = new Scanner(System.in);
                                int choice7;
                                ArrayList<DCCollection> listNGO = new ArrayList<DCCollection>(); ///////////////////////////////

                                do {
                                    ArrayList<Donor> donorViews = readDonorAids();
                                    ArrayList<Match> allMatch = readMatchFile();

                                    System.out.println();
                                    System.out.println("DC RECORDS");
                                    System.out.println("Donor      Phone          Aids         Quantity NGO          Manpower  Status");
                                    System.out.println("---------- -------------- ------------ -------- ------------ --------- ----------");
                                    for (int iMatch = 0; iMatch < allMatch.size(); iMatch++) {
                                            System.out.printf("%-10s %-14s %-10s %10d %-10s %10d %-10s %n",
                                            allMatch.get(iMatch).getDonor(),allMatch.get(iMatch).getPhone(),allMatch.get(iMatch).getAids(),
                                            allMatch.get(iMatch).getQuantity(),allMatch.get(iMatch).getNGO(),allMatch.get(iMatch).getManpower(),
                                            allMatch.get(iMatch).getStatus());

                                        if (allMatch.get(iMatch).getStatus().equals("Reserved")) {
                                            listNGO.add(new DCCollection(allMatch.get(iMatch).getNGO(), allMatch.get(iMatch).getManpower(), allMatch.get(iMatch).getStatus())); // test
                                        }
                                    }
                                    for (int iAids = 0; iAids < donorViews.size();iAids++) {
                                            System.out.printf("%-10s %-14s %-10s %10d %-10s %10s %-10s %n",
                                            donorViews.get(iAids).getName(),donorViews.get(iAids).getPhoneNumber(),donorViews.get(iAids).getAids(),
                                            donorViews.get(iAids).getQuantity(), "--" , "--", donorViews.get(iAids).getStatus());
                                    }

                                    Collections.sort(listNGO);
                                    System.out.println(); // test
                                    for (int ilistNGO = 0; ilistNGO < listNGO.size(); ilistNGO++){ // test
                                        System.out.println(listNGO.get(ilistNGO)); // test
                                    } // test

                                    System.out.println();
                                    System.out.println("Priority queue: [] (xxx has highest priority)");
                                    System.out.println("Option");
                                    System.out.println("1 - Enqueue an NGO");
                                    System.out.println("2 - Dequeue an NGO");
                                    System.out.println("0 - Exit");
                                    System.out.print("Command > ");

                                    choice7 = input4.nextInt();

                                    switch(choice7){
                                        case 1:
                                        System.out.println("Enqueue an NGO"); // test
                                        break;

                                        case 2:
                                        System.out.println("Dequeue an NGO"); // test
                                        break;

                                        case 0:
                                        System.out.println("Quit"); // test
                                        break;

                                    default:
                                        System.out.println("Please enter the right choice");
                                        break;
                                    }

                                } while (choice7 != 0);
                                page6 = 0;
                            }

                            else {
                                System.out.println();
                                System.out.println("Please enter the rigth type");
                                System.out.println("1: Choose again");
                                System.out.println("0: Go to Distribution center page");
                                System.out.print("> ");
        
                                int exit = input6.nextInt();
                                if (exit == 0) {
                                    page6 = 0;
                                }
                            }

                        }
                    }

                    else if (choice5 == 0) {
                        System.out.println("Quit"); // test
                        page4 = 0;
                    }

                    else {
                        System.out.println("Please enter the right choice");
                    }
                }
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

    ///////// method ///////////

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

    private static ArrayList<Donor> readDonorAids() throws IOException {
        ArrayList<Donor> donorViews = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("donorAids.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            int quantity = Integer.parseInt(items[3]); // convert String to int

            donorViews.add(new Donor(items[0], items[1], items[2], quantity, items[4]));
        }
        return donorViews;
    }

    private static ArrayList<NGO> readNGOAids() throws IOException {
        ArrayList<NGO> NGOViews = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("NGOAids.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            int manpower = Integer.parseInt(items[1]);
            int quantity = Integer.parseInt(items[3]); // convert String to int

            NGOViews.add(new NGO(items[0], manpower, items[2], quantity, items[4]));
        }
        return NGOViews;
    }

    private static ArrayList<Match> readMatchFile() throws IOException {
        ArrayList<Match> allMatch = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("matchedAids.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            int quantity = Integer.parseInt(items[3]); // convert String to int
            int manpower = Integer.parseInt(items[5]);
            allMatch.add(new Match(items[0], items[1], items[2], quantity, items[4], manpower, items[6]));
        }
        return allMatch;
    }

    private static void saveNewAccountToFile(ArrayList<NewAccount> accounts) throws IOException {
        // read donor.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < accounts.size(); i++)
            sb.append(accounts.get(i).toCSVString() + "\n");
        Files.write(Paths.get("account.csv"), sb.toString().getBytes());
    }

    private static void saveDonorAidToFile(ArrayList<Donor> accounts) throws IOException {
        // read donor.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < accounts.size(); i++)
            sb.append(accounts.get(i).toCSVString() + "\n");
        Files.write(Paths.get("donorAids.csv"), sb.toString().getBytes());
    }

    private static void saveNGOAidToFile(ArrayList<NGO> accounts) throws IOException {
        // read NGO.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < accounts.size(); i++)
            sb.append(accounts.get(i).toCSVString() + "\n");
        Files.write(Paths.get("NGOAids.csv"), sb.toString().getBytes());
    }

}